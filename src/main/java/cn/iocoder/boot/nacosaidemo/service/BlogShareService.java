package cn.iocoder.boot.nacosaidemo.service;

import cn.iocoder.boot.nacosaidemo.entity.BlogShare;
import cn.iocoder.boot.nacosaidemo.mapper.BlogShareMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 博客分享服务
 */
@Service
public class BlogShareService {

    @Autowired
    private BlogShareMapper shareMapper;

    /**
     * 记录分享
     */
    public BlogShare share(Long articleId, Long userId, String platform, String shareUrl) {
        BlogShare share = new BlogShare();
        share.setArticleId(articleId);
        share.setUserId(userId);
        share.setSharePlatform(platform);
        share.setShareUrl(shareUrl);
        shareMapper.insert(share);
        return share;
    }
}
