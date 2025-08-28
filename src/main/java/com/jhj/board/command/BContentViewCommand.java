package com.jhj.board.command;

import javax.servlet.http.HttpServletRequest;

import org.springframework.ui.Model;

import com.jhj.board.dao.BoardDao;
import com.jhj.board.dto.BoardDto;

public class BContentViewCommand implements BCommand {

	@Override
	public void execute(Model model, HttpServletRequest request) {
		String bnum = request.getParameter("bnum");
		BoardDao boardDao = new BoardDao();
		BoardDto boardDto = boardDao.contentView(bnum);
		model.addAttribute("boardDto", boardDto);

	}

}
