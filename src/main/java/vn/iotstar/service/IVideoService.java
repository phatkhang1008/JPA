package vn.iotstar.service;

import java.util.List;
import vn.iotstar.entity.Video;

public interface IVideoService {

    void insert(Video video);

    void update(Video video);

    void delete(int videoId) throws Exception; 

    Video findById(int videoId);                

    List<Video> findAll();

    List<Video> findByVideoName(String name);

    List<Video> findAll(int page, int pageSize);

    int count();
}
