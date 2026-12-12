package com.ict.jsp.tag;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.TagSupport;

/**
 * Custom tag with an attribute: prints cube of the given number.
 */
public class CubeTag extends TagSupport {
    private static final long serialVersionUID = 1L;
    private int number;

    public void setNumber(int number) {
        this.number = number;
    }

    @Override
    public int doStartTag() throws JspException {
        JspWriter out = pageContext.getOut();
        try {
            out.print(number * number * number);
        } catch (Exception e) {
            throw new JspException(e);
        }
        return SKIP_BODY;
    }
}

