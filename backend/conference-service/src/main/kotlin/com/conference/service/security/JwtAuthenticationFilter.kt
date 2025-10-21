package com.conference.service.security

import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter
import org.springframework.web.client.RestTemplate
import org.springframework.http.HttpEntity
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpMethod

@Component
class JwtAuthenticationFilter : OncePerRequestFilter() {

    private val restTemplate = RestTemplate()

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {
        val authHeader = request.getHeader("Authorization")

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            try {
                // Validate token with auth service
                val headers = HttpHeaders()
                headers.set("Authorization", authHeader)
                
                val entity = HttpEntity<String>(headers)
                val validationResponse = restTemplate.exchange(
                    "http://localhost:8081/api/auth/validate",
                    HttpMethod.POST,
                    entity,
                    Map::class.java
                )

                val body = validationResponse.body as? Map<*, *>
                val isValid = body?.get("valid") as? Boolean ?: false

                if (isValid) {
                    val username = body?.get("username") as? String
                    val capabilities = (body?.get("capabilities") as? List<*>)?.map { it.toString() } ?: emptyList()
                    
                    // Set user info in request attributes
                    request.setAttribute("username", username)
                    request.setAttribute("capabilities", capabilities)
                }
            } catch (e: Exception) {
                logger.error("Error validating token", e)
            }
        }

        filterChain.doFilter(request, response)
    }

    override fun shouldNotFilter(request: HttpServletRequest): Boolean {
        val path = request.requestURI
        return path.startsWith("/h2-console") ||
               path.startsWith("/api-docs") ||
               path.startsWith("/swagger-ui") ||
               path == "/swagger-ui.html"
    }
}
