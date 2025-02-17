package com.example.signdesign;

public class UserHelperClass {
    String regname,regEmail,regphone,regPass;

    public UserHelperClass() {}

    public UserHelperClass(String regname, String regEmail, String regphone, String regPass) {
        this.regname = regname;
        this.regEmail = regEmail;
        this.regphone = regphone;
        this.regPass = regPass;
    }

    public String getRegname() {
        return regname;
    }

    public void setRegname(String regname) {
        this.regname = regname;
    }

    public String getRegEmail() {
        return regEmail;
    }

    public void setRegEmail(String regEmail) {
        this.regEmail = regEmail;
    }

    public String getRegphone() {
        return regphone;
    }

    public void setRegphone(String regphone) {
        this.regphone = regphone;
    }

    public String getRegPass() {
        return regPass;
    }

    public void setRegPass(String regPass) {
        this.regPass = regPass;
    }
}
