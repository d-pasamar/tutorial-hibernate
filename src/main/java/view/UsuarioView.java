package view;

import controllers.UsuarioController;

public class UsuarioView {

	public static void main(String[] args) {

		// String usuario = new UsuarioController().createUsuario("Paola", "Fernandez",
		// "Telde");
		// String usuario = new UsuarioController().deleteUsuario(6);
		// String usuario = new UsuarioController().updateUsuario(1, "Raul");
		String usuario = new UsuarioController().getUsuario(6);

		System.out.println(usuario);
	}
}
