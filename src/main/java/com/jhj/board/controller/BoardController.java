package com.jhj.board.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.jhj.board.command.BCommand;
import com.jhj.board.command.BContentViewCommand;
import com.jhj.board.command.BListCommand;
import com.jhj.board.command.BWriteCommand;
import com.jhj.board.dao.BoardDao;
import com.jhj.board.dto.BoardDto;

@Controller
public class BoardController {
	
	BCommand command = null;
	
	@RequestMapping (value = "/write_form") // 글쓰기 양식 불러오기
	public String write_form() {
		return "writeForm";
	}
	
	@RequestMapping (value = "/write") // 쓴 글을 DB에 저장
	public String write(HttpServletRequest request,Model model) {
		command = new BWriteCommand();
		command.execute(model, request);;
		
		return "redirect:boardlist";
	}
	
	@RequestMapping (value = "/boardlist")
	public String boardlist(HttpServletRequest request,Model model) {
		command = new BListCommand();
		command.execute(model, request);
		
		return "boardlist";
	}
	
	@RequestMapping (value = "/content_view")
	public String content_view(HttpServletRequest request,Model model) {
		command = new BContentViewCommand();
		command.execute(model, request);
		
		return "contentView";
	}
	
}
