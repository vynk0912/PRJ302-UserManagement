/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fa26.user;

/**
 *
 * @author hd
 */
public class UserError {

    private String uIDError;
    private String nameError;
    private String roleIDError;
    private String passwordError;
    private boolean statusError;
    private String confirmError;
    private String errorMessage;

    public UserError() {
        this.uIDError = "";
        this.nameError = "";
        this.roleIDError = "";
        this.passwordError = "";
        this.confirmError = "";
        this.errorMessage = "";
    }

    public UserError(String uIDError, String nameError, String roleIDError, String passwordError, boolean statusError, String confirmError) {
        this.uIDError = uIDError;
        this.nameError = nameError;
        this.roleIDError = roleIDError;
        this.passwordError = passwordError;
        this.statusError = statusError;
        this.confirmError = confirmError;
    }

    public String getuIDError() {
        return uIDError;
    }

    public String getNameError() {
        return nameError;
    }

    public String getRoleIDError() {
        return roleIDError;
    }

    public String getPasswordError() {
        return passwordError;
    }

    public boolean isStatusError() {
        return statusError;
    }

    public String getConfirmError() {
        return confirmError;
    }

    public void setuIDError(String uIDError) {
        this.uIDError = uIDError;
    }

    public void setNameError(String nameError) {
        this.nameError = nameError;
    }

    public void setRoleIDError(String roleIDError) {
        this.roleIDError = roleIDError;
    }

    public void setPasswordError(String passwordError) {
        this.passwordError = passwordError;
    }

    public void setStatusError(boolean statusError) {
        this.statusError = statusError;
    }

    public void setConfirmError(String confirmError) {
        this.confirmError = confirmError;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

}
