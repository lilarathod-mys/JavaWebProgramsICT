package com.ict.jsp.tag;

import java.util.Calendar;
import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.TagSupport;

/**
 * Simple custom tag that prints current date/time.
 */
public class TodayTag extends TagSupport {
    private static final long serialVersionUID = 1L;

    @Override
    public int doStartTag() throws JspException {
        JspWriter out = pageContext.getOut();
        try {
            out.print(Calendar.getInstance().getTime());
        } catch (Exception e) {
            throw new JspException(e);
        }
        return SKIP_BODY;
    }
}

