package application;

import javafx.scene.control.PasswordField;
import javafx.scene.control.Skinnable;
import javafx.scene.control.TextField;
import javafx.scene.control.skin.TextFieldSkin;

public class MySkin extends TextFieldSkin{

	private final String maskChar;
	
	public MySkin(TextField arg0 ,String maskChar) {
		this.maskChar =maskChar;
		super(arg0);
	}
	
	@Override
	protected String maskText(String text) {
		if (getSkinnable() instanceof PasswordField ) {
			return maskChar.repeat(text.length());
		}else {
			return text;
		}
	}

}
