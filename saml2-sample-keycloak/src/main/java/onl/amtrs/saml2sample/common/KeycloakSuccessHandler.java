package onl.amtrs.saml2sample.common;

import java.io.IOException;

import org.springframework.security.core.Authentication;
import org.springframework.security.saml2.provider.service.authentication.Saml2ResponseAssertionAccessor;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

/**
 * Keycloak認可成功ハンドラ
 */
@Component
public class KeycloakSuccessHandler implements AuthenticationSuccessHandler {

	/**
	 * このハンドラを使って、Keycloakから取得できた属性やロールを取得し、
	 * Spring側のセッションに持たせることで、Webアプリで利用することができる
	 */
	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
			Authentication authentication) throws IOException, ServletException {
		// HttpSessionにKeycloakから取得したPrincipalをセットする
		HttpSession session = request.getSession();
		Saml2ResponseAssertionAccessor accessor = (Saml2ResponseAssertionAccessor) authentication.getCredentials();
		session.setAttribute("username", accessor.getFirstAttribute("username"));
		session.setAttribute("attributes", accessor.getAttributes());
		
		// ダッシュボードへリダイレクト
		response.sendRedirect("/dashboard");
	}

}
