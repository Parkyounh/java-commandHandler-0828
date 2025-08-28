package test2;

import java.lang.reflect.InvocationTargetException;

public class Main {
	public static void main(String[] args) {
		//리플렉션으로 불러올 클래스 이름
		String handlerClassName = "test2.ByeCommandHandler";
		
		try {
			//클래스 로드
			Class<?> handlerClass = Class.forName(handlerClassName);
			//인스턴스 생성
			CommandHandler handlerInstance = (CommandHandler)handlerClass.getDeclaredConstructor().newInstance();
			
			handlerInstance.execute();
		} catch (ClassNotFoundException | InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException | NoSuchMethodException | SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
