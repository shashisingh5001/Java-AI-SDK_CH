package com.sdkintegration.servlet;


import java.io.IOException;
import java.io.PrintWriter;

import com.sdkintegration.cmd.Cmd;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class CreateCmdServlet extends HttpServlet{


	private static final long serialVersionUID = 1L;

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String ret = "{\"ret\":\"ok\"}";
		try {
			String cmd = "";
			String sn = request.getParameter("sn");
			String cmdType = request.getParameter("cmdType");
			if (null != cmdType && cmdType.length() > 0) {
				if (cmdType.equals("openDoor")) {// â—Žcommand that has already been defined
					cmd = Cmd.openDoor();
				} else if (cmdType.equals("userDefined")) {
					String originalCmd = request.getParameter("originalCmd");// original command
					if (originalCmd != null && !originalCmd.trim().equals("")) {
						cmd = originalCmd;
					}
				}
			}
			if (cmd != null && cmd.length() > 0) {
				System.out.println(cmd);
				Cmd.addDevCmd(sn, cmd);
			}
		} catch (Exception e) {
			ret = "{\"ret\":\"error\"}";
		}
		PrintWriter out = response.getWriter();
		out.write(ret);
		out.flush();
		out.close();

	}

	
}
