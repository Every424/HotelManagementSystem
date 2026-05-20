package com.entity.view;

import com.entity.RuzhuanpaiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
 

/**
 * 入住安排
 * 后端返回视图实体辅助类   

 */
@TableName("ruzhuanpai")
public class RuzhuanpaiView  extends RuzhuanpaiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public RuzhuanpaiView(){
	}
 
 	public RuzhuanpaiView(RuzhuanpaiEntity ruzhuanpaiEntity){
 	try {
			BeanUtils.copyProperties(this, ruzhuanpaiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}
}
