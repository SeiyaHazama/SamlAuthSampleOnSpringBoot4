package onl.amtrs.saml2sample.controller;

import java.io.IOException;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpServletResponse;

@Controller
public class IndexController {
	
	/**
	 * ログインページに遷移する。
	 * すでにログインしているかどうかの判定はSessionComponentで実施する。
	 * @return
	 */
	@GetMapping({"/", "/index"})
	public String index() {
		return "index";
	}
	
	/**
	 * Keycloakのログインページへリダイレクト
	 * Spring Security SAML2の認証エンドポイント
	 * "/saml2/authenticate/{registrationId}"に転送することで
	 * 直接Keycloakログイン画面へ遷移できる
	 * @param response		HTTPレスポンス
	 * @throws IOException	リダイレクト送信エラー
	 */
	@GetMapping("/signin")
	public void signin(HttpServletResponse response) throws IOException {
		response.sendRedirect("/saml2/authenticate/my-client");
	}
	
	
}
