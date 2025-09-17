package group.litfish.litfishgroupquotations.configuration;

import group.litfish.litfishgroupquotations.entity.FishUser;
import group.litfish.litfishgroupquotations.service.FishUserService;
import org.apache.shiro.authc.*;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.lang.util.ByteSource;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.springframework.beans.factory.annotation.Autowired;

public class MyShiroRealm extends AuthorizingRealm {
    @Autowired
    private FishUserService fishUserService;

    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principalCollection) {
        SimpleAuthorizationInfo authorizationInfo = new SimpleAuthorizationInfo();
        String userName = (String)principalCollection.getPrimaryPrincipal();
        FishUser fishUserByName = fishUserService.getFishUserByName(userName);

        return null;
    }

    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken authenticationToken) throws AuthenticationException {
        String username = (String) authenticationToken.getPrincipal();
        FishUser user = fishUserService.getFishUserByName(username);

        if (user == null) {
            throw new UnknownAccountException(); // 用户不存在
        }

        // 返回认证信息，Shiro会自动比较token中的密码和这里的密码
        return new SimpleAuthenticationInfo(
                user.getName(),          // 用户名（主体）
                user.getPassword(),          // 从数据库获取的已加密的密码
                ByteSource.Util.bytes(FishUser.salt), // 盐
                getName()                    // Realm name
        );

    }
}
