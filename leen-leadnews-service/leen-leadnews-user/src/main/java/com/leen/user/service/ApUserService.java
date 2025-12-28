package com.leen.user.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.leen.model.common.dtos.ResponseResult;
import com.leen.model.user.dtos.LoginDto;
import com.leen.model.user.pojos.ApUser;

/**
 * @author Leen
 * @date 2025-12-29 00:47:27
 */
public interface ApUserService extends IService<ApUser> {

    /**
     * app端登录
     * @param dto
     * @return
     */
    public ResponseResult login(LoginDto dto);

}
