package onl.amtrs.saml2sample.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import onl.amtrs.saml2sample.common.SessionComponent;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

  /**
   * 共通処理クラスの登録
   */
  @Bean
  SessionComponent sessionComponent() {
    return new SessionComponent();
  }
  
  /**
   * 共通処理の追加メソッド
   */
  @Override
  public void addInterceptors(InterceptorRegistry registry) {
    // PrehandleComponentの追加
    // ただし、"/"、"/index"、"/signin"のリクエスト時は処理対象外
    registry.addInterceptor(sessionComponent())
      .addPathPatterns("/*") // すべてのリクエストに対して、PrehandleComponentを実行
      .excludePathPatterns("/", "/index", "/signin"); // ただし、左記に合致するリクエストに対しは実行しない
  }
}
