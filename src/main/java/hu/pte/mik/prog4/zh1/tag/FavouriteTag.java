package hu.pte.mik.prog4.zh1.tag;

import hu.pte.mik.prog4.zh1.model.Phone;
import hu.pte.mik.prog4.zh1.service.PhoneService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.PageContext;
import jakarta.servlet.jsp.tagext.SimpleTagSupport;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import java.util.stream.Stream;

public class FavouriteTag extends SimpleTagSupport {
    private final PhoneService phoneService = new PhoneService();

    @Override
    public void doTag() throws JspException, IOException {
        JspWriter out = getJspContext().getOut();
        var context = (PageContext) getJspContext();
        var request = (HttpServletRequest) context.getRequest();

        var favouritePhone = Optional.ofNullable(request.getCookies())
                .map(Stream::of)
                .orElse(Stream.empty())
                .filter(cookie -> "favouritePhone".equals(cookie.getName()))
                .findFirst()
                .map(cookie -> URLDecoder.decode(cookie.getValue(), StandardCharsets.UTF_8))
                .orElse(null);

        if(favouritePhone != null){
            Long favouritePhoneId = Long.parseLong(favouritePhone);
            Phone favouritePhoneObj = phoneService.findById(favouritePhoneId);

            if(favouritePhoneObj != null){
                out.print("Your favourite phone is: " + favouritePhoneObj.getManufacturer() + " " + favouritePhoneObj.getType() + " (" + favouritePhoneObj.getImei() + ")");
            }
            else{
                out.print("Your favourite phone is not found!");
            }
        }
        else{
            out.print("You do not have a favourite phone yet.");
        }
    }
}
