package repository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import config.DBConnection;
import model.PassportBean;

public class PassportRepository {

	// public static void main(String[] args) {
	// insertPassport("PV", "B003", "Myanmar", LocalDate.now(), LocalDate.now());

	// updatePassport("C002", LocalDate.now(), 5);
	// deletePassport(3);
	// getAllPassport();
	// System.out.println(getAllPassport1());

	/*
	 * PassportBean obj = new PassportBean(); obj.setPassportType("PV");
	 * obj.setPassportNumber("B003"); obj.setNationality("Myanmar");
	 * obj.setIssueDate(LocalDate.now()); obj.setExpiryDate(LocalDate.now());
	 */
	// }

	public int insertPassport(int userId,PassportBean obj) {
		int i = 0;

		String sql = "insert into passport(passport_type,passport_number,nationality,issue_date,expiry_date) values(?,?,?,?,?)";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, obj.getPassportType());
			ps.setString(2, obj.getPassportNumber());
			ps.setString(3, obj.getNationality());
			ps.setDate(4, Date.valueOf(obj.getIssueDate()));
			ps.setDate(5, Date.valueOf(obj.getExpiryDate()));

			i = ps.executeUpdate();
			if (i > 0) {

				String sql1 = "select max(id) as max_id from passport";
				try (PreparedStatement ps1 = con.prepareStatement(sql1); ResultSet rs = ps1.executeQuery()) {
					if (rs.next()) {
						i = rs.getInt("max_id");
						if(i>0) {
							String sql2="update users set passport_id=? where id=?";
							try(PreparedStatement ps2=con.prepareStatement(sql2)){
								ps2.setInt(1, i);
								ps2.setInt(2, userId);
								i=ps2.executeUpdate();
							}
						}
					}
					
				}
			}

		} catch (SQLException e) {
			System.out.println("Insert error : " + e.getMessage());
		}

		return i;
	}

	public int updatePassport(String passportNumber, LocalDate issueDate, int id) {
		int i = 0;

		String sql = "update passport set passport_number = ? , issue_date=? where id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, passportNumber);
			ps.setDate(2, Date.valueOf(issueDate));
			ps.setInt(3, id);

			i = ps.executeUpdate();

		} catch (SQLException e) {
			System.out.println("update error : " + e.getMessage());
		}

		return i;
	}

	public int deletePassport(int id) {
		int i = 0;

		String sql = "delete from passport where id=?";

		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);

			i = ps.executeUpdate();

		} catch (SQLException e) {
			System.out.println("delete error : " + e.getMessage());
		}

		return i;
	}

	/*
	 * public static void getAllPassport() { Connection con =
	 * DBConnection.getConnection(); String sql = "SELECT * FROM passport";
	 * 
	 * try { PreparedStatement ps = con.prepareStatement(sql); ResultSet rs =
	 * ps.executeQuery(); while (rs.next()) { System.out.println("type : " +
	 * rs.getString("passport_type")); System.out.println("number : " +
	 * rs.getString("passport_number")); System.out.println("expiry date : " +
	 * rs.getDate("expiry_date")); }
	 * 
	 * } catch (SQLException e) { System.out.println("select error : " +
	 * e.getMessage()); } }
	 */

	public List<PassportBean> getAllPassport() {
		List<PassportBean> list = new ArrayList<PassportBean>();

		String sql = "SELECT * FROM passport";

		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				PassportBean obj = new PassportBean();
				obj.setPassportType(rs.getString("passport_type"));
				obj.setPassportNumber(rs.getString("passport_number"));
				obj.setExpiryDate(rs.getDate("expiry_date").toLocalDate());

				list.add(obj);
			}

		} catch (SQLException e) {
			System.out.println("select error : " + e.getMessage());
		}

		return list;
	}
}
