package com.ict.jsp.tag;

import jakarta.servlet.jsp.JspException;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.tagext.TagSupport;

/**
 * Custom tag that computes number^power.
 * Usage: <m:power number="2" power="5" /> prints 32
 */
public class PowerTag extends TagSupport {
    private static final long serialVersionUID = 1L;
    private int number;
    private int power;

    public void setPower(int power) {
        this.power = power;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    @Override
    public int doStartTag() throws JspException {
        JspWriter out = pageContext.getOut();
        try {
            long result = 1;
            for (int i = 0; i < power; i++) {
                result *= number;
            }
            out.print(result);
        } catch (Exception e) {
            throw new JspException(e);
        }
        return SKIP_BODY;
    }

    @Override
    public void release() {
        number = 0;
        power = 0;
        super.release();
    }
}

