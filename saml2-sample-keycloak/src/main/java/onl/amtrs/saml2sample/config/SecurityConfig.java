package onl.amtrs.saml2sample.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

/**
 * Spring Securityの全体設定クラス。
 * SAML2によるSSO（Keycloak連携）を用いた認証・認可を構成する。
 * 認可ルール、ログイン・ログアウトの遷移先、SAMLメタデータ生成などを定義。
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

	/**
	 * Spring Securityのフィルタチェーン設定を構築する。
	 * 本設定ではSAML2を利用したSSO（Keycloak連携）を行う。
	 * @param httpSecurity	Spring SecurityのHttpSecurity設定オブジェクト
	 * @return				セキュリティフィルタチェーン
	 * @throws Exception	セキュリティ設定中の例外
	 */
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity httpSecurity,
			AuthenticationSuccessHandler successHandler)
			throws Exception {
		httpSecurity
				// ===== 認可設定 =====
				.authorizeHttpRequests(authz -> authz
						// 誰でもアクセス可能なエンドポイント（用途：トップページやログイン導線用）
						.requestMatchers("/").permitAll()
						.requestMatchers("/index").permitAll()
						// 上記以外のエンドポイントは認証が必要
						.anyRequest().authenticated())
				// ===== 認証（SAML2）設定 =====
				.saml2Login(saml2Login -> saml2Login
						// SAML2ログイン成功ハンドラ（セッション設定、ダッシュボードへのリダイレクト）
						.successHandler(successHandler))
				// ===== Spring Securityログアウト設定 ====
				// ＊この設定ではKeycloak側のログアウトは行わない（Keycloak連動は別途実装）
				.logout(logout -> logout
						// Spring Securityのセッション終了後のリダイレクト先
						.logoutSuccessUrl("/"))
	            // ===== メタデータ生成 =====
	            // このエンドポイントにアクセスすると、SP（サービスプロバイダ）メタデータXMLを生成
	            // http://localhost:xxxx/saml2/service-provider-metadata/{registrationId}
	            // このXMLをKeycloakのSAMLクライアント設定にインポートできる
				// 不要時はコメント化しておくこと
				.saml2Metadata(Customizer.withDefaults())
				// ===== CSRF対策設定 =====
				// POST等の状態変更リクエストにCSRFトークンを要求する。
				// 特定パスだけ無効化する場合は
				// .csrf(csrf -> csrf.ignoringRequestMatchers("/contextPath/endPoint"));とする。
				.csrf(Customizer.withDefaults());
		return httpSecurity.build();
	}

}