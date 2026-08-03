package br.com.mariapereira.todolist.utils;

import java.beans.PropertyDescriptor;
import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;

public class Utils {

    public static void copyNonNullProperties(Object source, Object target){
        BeanUtils.copyProperties(source, target, getNullPropertyNames(source)); //usando o metodo do BeanUtils para copiar os valores/propriedades de um objeto para outro objeto
    }

    public static String[] getNullPropertyNames(Object source){
        final BeanWrapper src = new BeanWrapperImpl(source);

         PropertyDescriptor[] pds = src.getPropertyDescriptors();

         Set<String> emptyNames = new HashSet<>();
         
         for(PropertyDescriptor pd : pds){ //Verifico se a propriedade é nula. Ser for null, adiciono o nome da propriedade no conjunto
            Object srcValue = src.getPropertyValue(pd.getName()); //Obtendo o valor da propriedade atual
            if(srcValue == null){
                emptyNames.add(pd.getName()); //colocando nome nas propriedades nulas
            }
         }

         String[] result = new String[emptyNames.size()]; //Array de String para armazenar o nome das propriedades
         return emptyNames.toArray(result);

    }
    
}
