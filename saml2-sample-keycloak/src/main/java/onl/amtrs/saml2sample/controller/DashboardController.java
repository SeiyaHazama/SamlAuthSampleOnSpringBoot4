package onl.amtrs.saml2sample.controller;

import java.io.IOException;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;



@Controller
@RequiredArgsConstructor
public class DashboardController {
	
	private final HttpSession session;
	
	/**
	 * ダッシュボードへ遷移する。
	 * KeycloakSuccessHandlerで取得した属性をModelにセットする
	 * @param model
	 * @return
	 */
	@GetMapping("/dashboard")
	public String dashboard(Model model) {
		
		model.addAttribute("attributes", session.getAttribute("attributes"));
		
		return "dashboard";
	}
	
	/**
	 * Springのセッション破棄とKeycloakのログアウト要求を行う
	 * @param response
	 * @throws IOException
	 */
	@GetMapping("/shutdown")
	public void shutdown(HttpServletResponse response) throws IOException {
		// セッション破棄（Spring Securityのログアウト処理）
		session.invalidate();
		// KeycloakのログアウトURLへリダイレクト
		String keycloakLogoutUrl = "http://localhost:8080/realms/demo/protocol/openid-connect/logout";
		response.sendRedirect(keycloakLogoutUrl);
	}
	
}
