package jdbc02;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

import config.ConnectionFactory;

public class Jdbc02Connect {
	public static void main(String[] args) {
		try (Connection connection = ConnectionFactory.getConnection()) {
			System.out.println("接続成功");
			
			DatabaseMetaData metaData = connection.getMetaData();
			System.out.println("DB製品名; " + metaData.getDatabaseProductName());
			System.out.println("DBバージョン: " + metaData.getDatabaseProductVersion());
			System.out.println("URL: " + metaData.getURL());
			System.out.println("ユーザー: " + metaData.getUserName());
		}catch (SQLException e) {
			System.out.println("接続失敗");
			System.out.println("メッセージ: " + e.getMessage());
		}
	}
}
