package edu.infosys.lostAndFoundApplication.dao;

import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import edu.infosys.lostAndFoundApplication.bean.LostFoundItem;

@Service
@Repository
public class LostFoundItemDaoImpl implements LostFoundItemDao {

	private LostFoundItemRepository repository;
	
	@Override
	public void save(LostFoundItem item) {
		repository.save(item);
	}

	@Override
	public List<LostFoundItem> findAll() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}

	@Override
	public Long generateId() {
		Long id = repository.findMaxId();
		if(id == null)
			id = 100001L;
		else
			id++;
		return id;
	}

	@Override
	public List<LostFoundItem> notFoundItemList() {
		return repository.notFoundItemList();
	}

	@Override
	public List<LostFoundItem> foundItemList() {
		return repository.foundItemList();
	}

	@Override
	public LostFoundItem findById(Long id) {
		return repository.findById(id).get();
	}

	@Override
	public void deleteById(Long id) {
		repository.deleteById(id);
	}

}
