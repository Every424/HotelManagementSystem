package com.entity.view;

import com.entity.JiudiankefangEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
 

/**
 * 酒店客房
 * 后端返回视图实体辅助类   

 */
@TableName("jiudiankefang")
public class JiudiankefangView  extends JiudiankefangEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public JiudiankefangView(){
	}
 
 	public JiudiankefangView(JiudiankefangEntity jiudiankefangEntity){
 	try {
			BeanUtils.copyProperties(this, jiudiankefangEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}
}
