package com.community.server.service;

import com.community.server.entity.User;
import com.community.server.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final UserRepository userRepository;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User oAuth2User = super.loadUser(userRequest);
        String registrationId = userRequest.getClientRegistration().getRegistrationId();
        String userNameAttributeName = userRequest.getClientRegistration()
                .getProviderDetails().getUserInfoEndpoint().getUserNameAttributeName();

        Map<String, Object> attributes = oAuth2User.getAttributes();

        // Extract info based on provider (Google vs Kakao)
        String email = "";
        String name = "";
        String providerId = "";
        String profileImage = "";

        if ("google".equals(registrationId)) {
            email = (String) attributes.get("email");
            name = (String) attributes.get("name");
            providerId = (String) attributes.get("sub");
            profileImage = (String) attributes.get("picture");
        } else if ("kakao".equals(registrationId)) {
            // Kakao logic (simplified, structure varies)
            Map<String, Object> kakaoAccount = (Map<String, Object>) attributes.get("kakao_account");
            Map<String, Object> profile = (Map<String, Object>) kakaoAccount.get("profile");
            email = (String) kakaoAccount.get("email");
            name = (String) profile.get("nickname");
            providerId = String.valueOf(attributes.get("id"));
            profileImage = (String) profile.get("profile_image_url");
        }

        saveOrUpdateUser(email, name, registrationId, providerId, profileImage);

        return oAuth2User;
    }

    private void saveOrUpdateUser(String email, String name, String provider, String providerId, String profileImage) {
        User user = userRepository.findByEmail(email)
                .map(entity -> {
                    entity.setName(name);
                    entity.setProfileImageUrl(profileImage);
                    return entity;
                })
                .orElse(User.builder()
                        .email(email)
                        .name(name)
                        .provider(provider)
                        .providerId(providerId)
                        .profileImageUrl(profileImage)
                        .build());
        userRepository.save(user);
    }
}
