package com.oJudge.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.oJudge.model.dto.question_submit.QuestionSubmitAddRequest;
import com.oJudge.model.dto.question_submit.QuestionSubmitQueryRequest;
import com.oJudge.model.entity.QuestionSubmit;
import com.baomidou.mybatisplus.extension.service.IService;
import com.oJudge.model.entity.User;
import com.oJudge.model.vo.QuestionSubmitVO;

/**
 * @author l1577
 * @description 针对表【question_submit(题目提交表)】的数据库操作Service
 * @createDate 2025-06-18 16:06:42
 */
public interface QuestionSubmitService extends IService<QuestionSubmit> {
    /**
     * 点赞
     *
     * @param questionSubmitAddRequest
     * @param loginUser
     * @return
     */
    long doQuestionSubmit(QuestionSubmitAddRequest questionSubmitAddRequest, User loginUser);

    /**
     * 获取查询条件
     *
     * @param questionQueryRequest
     * @return
     */
    QueryWrapper<QuestionSubmit> getQueryWrapper(QuestionSubmitQueryRequest questionQueryRequest);

    /**
     * 获取题目封装
     *
     * @param questionSubmit
     * @param loginUser
     * @return
     */
    QuestionSubmitVO getQuestionSubmitVO(QuestionSubmit questionSubmit, User loginUser);

    /**
     * 分页获取题目封装
     *
     * @param questionSubmitPage
     * @param loginUser
     * @return
     */
    Page<QuestionSubmitVO> getQuestionSubmitVOPage(Page<QuestionSubmit> questionSubmitPage, User loginUser);
}
