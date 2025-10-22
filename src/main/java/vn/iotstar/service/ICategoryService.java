package vn.iotstar.service;

import java.util.List;

import vn.iotstar.Dao.ICategoryDao;
import vn.iotstar.Dao.impl.CategoryDaoImpl;
import vn.iotstar.entity.Category;

public interface ICategoryService {

	int count();

	List<Category> findAll(int page, int pageSize);

	List<Category> findByCategoryname(String catName);

	List<Category> findAll();

	Category findById(int cateId);

	void delete(int cateId) throws Exception;

	void update(Category category);

	void insert(Category category);

	ICategoryDao categoryDao = new CategoryDaoImpl();

}
