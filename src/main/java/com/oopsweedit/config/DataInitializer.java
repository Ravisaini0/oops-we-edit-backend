package com.oopsweedit.config;

import com.oopsweedit.entity.SeoSettings;
import com.oopsweedit.entity.Service;
import com.oopsweedit.entity.User;
import com.oopsweedit.repository.PortfolioCategoryRepository;
import com.oopsweedit.repository.SeoSettingsRepository;
import com.oopsweedit.repository.ServiceRepository;
import com.oopsweedit.repository.TestimonialRepository;
import com.oopsweedit.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ServiceRepository serviceRepository;
    private final SeoSettingsRepository seoSettingsRepository;
    private final TestimonialRepository testimonialRepository;
    private final PortfolioCategoryRepository portfolioCategoryRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.seed.enabled:false}")
    private boolean seedAdminEnabled;

    @Value("${app.admin.email:}")
    private String adminEmail;

    @Value("${app.admin.username:admin}")
    private String adminUsername;

    @Value("${app.admin.password:}")
    private String adminPassword;

    @Override
    public void run(String... args) {
        seedAdmin();
        seedServices();
        seedPortfolioCategories();
        seedSeoSettings();
        seedTestimonials();
    }

    private void seedAdmin() {
        if (!seedAdminEnabled) {
            log.info("Admin seeding disabled. Set APP_ADMIN_SEED_ENABLED=true for first-time setup.");
            return;
        }

        if (adminEmail == null || adminEmail.isBlank() || adminPassword == null || adminPassword.length() < 12) {
            log.warn("Admin seeding skipped. APP_ADMIN_EMAIL and a 12+ character APP_ADMIN_PASSWORD are required.");
            return;
        }

        String normalizedEmail = adminEmail.trim().toLowerCase();
        if (!userRepository.existsByEmail(normalizedEmail)) {
            User admin = User.builder()
                    .username(adminUsername == null || adminUsername.isBlank() ? "admin" : adminUsername.trim())
                    .email(normalizedEmail)
                    .password(passwordEncoder.encode(adminPassword))
                    .role(User.Role.ADMIN)
                    .active(true)
                    .build();
            userRepository.save(admin);
            log.info("Default admin created: {}", normalizedEmail);
        }
    }

    private void seedServices() {
        if (serviceRepository.count() == 0) {
            List<Service> services = List.of(
                    Service.builder().icon("design").title("Graphic Design").description("Logos, posters, banners and brand identity design.").price("INR 500").color("#F5C518").displayOrder(1).active(true).build(),
                    Service.builder().icon("video").title("Video Editing").description("Cinematic edits, reels, shorts and promotional videos.").price("INR 1000").color("#FF6B6B").displayOrder(2).active(true).build(),
                    Service.builder().icon("content").title("Content Creation").description("Thumbnails, social content and engaging visuals.").price("INR 800").color("#4ECDC4").displayOrder(3).active(true).build(),
                    Service.builder().icon("social").title("Social Media").description("Content strategy, posts and brand growth.").price("INR 2000").color("#A855F7").displayOrder(4).active(true).build(),
                    Service.builder().icon("reels").title("Reel Editing").description("Shorts and reels that grab attention.").price("INR 700").color("#F97316").displayOrder(5).active(true).build(),
                    Service.builder().icon("thumbnail").title("Thumbnail Design").description("High CTR thumbnails that drive clicks.").price("INR 300").color("#22C55E").displayOrder(6).active(true).build()
            );
            serviceRepository.saveAll(services);
            log.info("Default services seeded");
        }
    }

    private void seedPortfolioCategories() {
        if (portfolioCategoryRepository.count() == 0) {
            List<String> names = List.of("Posters", "Reels", "Shorts", "Thumbnails", "Logos", "Branding");
            for (int i = 0; i < names.size(); i++) {
                portfolioCategoryRepository.save(
                        com.oopsweedit.entity.PortfolioCategory.builder()
                                .name(names.get(i))
                                .displayOrder(i + 1)
                                .active(true)
                                .build()
                );
            }
            log.info("Default portfolio categories seeded");
        }
    }

    private void seedSeoSettings() {
        if (seoSettingsRepository.count() == 0) {
            SeoSettings seo = SeoSettings.builder()
                    .siteTitle("OOPS! WE-EDIT | Creative Design & Editing Studio - Jaipur")
                    .metaDescription("OOPS! WE-EDIT - Premium Creative Design & Editing Studio in Jaipur. Turning your OOPS into WOW.")
                    .keywords("video editing jaipur, graphic design, reel editing, thumbnail design, content creation")
                    .ogTitle("OOPS! WE-EDIT - Creative Design Studio")
                    .ogDescription("Turning your OOPS into WOW. Premium creative studio in Jaipur.")
                    .robotsTxt("User-agent: *\nAllow: /")
                    .canonicalUrl("https://oopsweedit.com")
                    .build();
            seoSettingsRepository.save(seo);
            log.info("Default SEO settings seeded");
        }
    }

    private void seedTestimonials() {
        if (testimonialRepository.count() == 0) {
            testimonialRepository.saveAll(List.of(
                    com.oopsweedit.entity.Testimonial.builder().name("Ankit Sharma").role("Business Owner").text("OOPS! WE-EDIT delivered beyond my expectations. Their creativity and dedication is unmatched.").rating(5).avatar("AS").displayOrder(1).active(true).build(),
                    com.oopsweedit.entity.Testimonial.builder().name("Priya Verma").role("Content Creator").text("Amazing work. My YouTube thumbnails now have much better CTR and the team understands exactly what I need.").rating(5).avatar("PV").displayOrder(2).active(true).build(),
                    com.oopsweedit.entity.Testimonial.builder().name("Rohit Gupta").role("Instagram Influencer").text("Best editing studio in Jaipur. They transformed my raw footage into a cinematic reel.").rating(5).avatar("RG").displayOrder(3).active(true).build()
            ));
            log.info("Default testimonials seeded");
        }
    }
}
