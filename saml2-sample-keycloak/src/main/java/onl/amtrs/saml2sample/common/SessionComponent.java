package onl.amtrs.saml2sample.common;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class SessionComponent implements HandlerInterceptor {
	
	  /**
	   * セッション関連の共通処理（preHandle）
	   * セッションが生きていない場合はタイムアウトとみなし、トップ画面にリダイレクトする。
	   * HandlerInterceptor > preHandleはリクエスト処理前に実行
	   */
	  @Override
	  public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
	    throws Exception {
	    if (request.getSession().getAttribute("username") != null) {
	      return true;
	    } else {
	      response.sendRedirect("/index");
	      return false;
	    }
	  }

}
