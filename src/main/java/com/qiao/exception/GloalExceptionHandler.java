package com.qiao.exception;

import com.qiao.dto.ResultData;
import com.qiao.dto.ResultMsg;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;

/**
 * 全局统一异常处理
 * @author wangxin
 *
 */
@RestControllerAdvice
public class GloalExceptionHandler {

	private final static Logger LOGGER = LoggerFactory.getLogger(GloalExceptionHandler.class);

	@ExceptionHandler(Exception.class)
    public ResultData handleException(Exception e ) {
		HttpServletRequest request = getHttpRequest();
		LOGGER.error(request.getRequestURI()+"【全局异常处理】 Exception,"+e.getMessage(),e);
		return new ResultData(ResultMsg.ERROR);
    }

	@ExceptionHandler(MethodArgumentNotValidException.class)
    public ResultData handleException(MethodArgumentNotValidException e ) {
		BindingResult bindingResult = e.getBindingResult();
		HttpServletRequest request = getHttpRequest();
		LOGGER.error(request.getRequestURI()+"【全局异常处理】 MethodArgumentNotValidException,"+e.getMessage(),e);
		if(bindingResult.hasErrors()){
			return new ResultData(ResultMsg.ERROR_REQUEST_INFO.code,bindingResult.getFieldError().getDefaultMessage());
		}
		return new ResultData(ResultMsg.ERROR);
    }

	/**
	 * 支持RequestParam进行@Validated校验
	 * @param e
	 * @return
	 */
	@ExceptionHandler(ConstraintViolationException.class)
	public ResultData handleValidationException(ConstraintViolationException e){
		for(ConstraintViolation<?> s:e.getConstraintViolations()){
			return new ResultData(ResultMsg.ERROR_REQUEST_INFO.code,s.getInvalidValue()+": "+s.getMessage());
		}
		return new ResultData(ResultMsg.ERROR);
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResultData handleException(IllegalArgumentException e ) {
		HttpServletRequest request = getHttpRequest();
		LOGGER.error(request.getRequestURI()+"【全局异常处理】 IllegalArgumentException,"+e.getMessage(),e);
		return new ResultData(ResultMsg.ERROR_REQUEST_INFO.code,e.getMessage());
	}

	@ExceptionHandler(BizException.class)
    public ResultData handleException(BizException e ) {
		HttpServletRequest request = getHttpRequest();
		LOGGER.error(request.getRequestURI()+"【全局异常处理】 BizException,"+e.getMessage(),e);
		return new ResultData(e.getCode(),e.getMessage(),e.getData());
    }

    /**
     * form表单提交进行数据绑定异常处理
     *
     * @param e
     * @return
     */
    @ExceptionHandler(BindException.class)
	public ResultData handleException(BindException e){
		HttpServletRequest request = getHttpRequest();
		LOGGER.error(request.getRequestURI()+"【全局异常处理】 BindException,"+e.getMessage(),e);
		FieldError filedError = e.getFieldError();
		if (filedError != null){
		    return new ResultData(ResultMsg.ERROR_REQUEST_INFO.code,filedError.getDefaultMessage());
		}
        return new ResultData(ResultMsg.ERROR);
	}
	private HttpServletRequest getHttpRequest(){
		return ((ServletRequestAttributes)RequestContextHolder.getRequestAttributes()).getRequest();
	}

}
