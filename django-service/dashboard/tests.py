from django.test import TestCase
from django.urls import reverse


class DashboardViewsTests(TestCase):
    def _login(self):
        return self.client.post(
            reverse("dashboard:login"),
            {"username": "admin.test", "password": "secret"},
        )

    def test_unauthenticated_redirects_to_login(self):
        response = self.client.get(reverse("dashboard:index"))
        self.assertRedirects(response, reverse("dashboard:login"))

    def test_login_page_uses_split_editorial_design_and_unique_fonts(self):
        response = self.client.get(reverse("dashboard:login"))
        self.assertEqual(response.status_code, 200)
        html = response.content.decode()
        self.assertIn("Brygada+1918", html)
        self.assertIn("Hanken+Grotesk", html)
        self.assertNotIn("Fraunces", html)
        self.assertNotIn("backdrop-filter", html)
        self.assertIn("adrianna-geo-1rBg5YSi00c-unsplash.jpg", html)

    def test_authenticated_pages_render_cleanly(self):
        login_resp = self._login()
        self.assertRedirects(login_resp, reverse("dashboard:index"))

        pages = [
            reverse("dashboard:index"),
            reverse("dashboard:case_registry"),
            reverse("dashboard:case_detail", args=["CASE-2026-0142"]),
            reverse("dashboard:document_list"),
            reverse("dashboard:upload_document"),
            reverse("dashboard:edit_document", args=["DOC-1001"]),
            reverse("dashboard:delete_document", args=["DOC-1001"]),
            reverse("dashboard:audit_log"),
            reverse("dashboard:ai_document_analysis", args=["DOC-1001"]),
        ]
        for url in pages:
            resp = self.client.get(url)
            self.assertEqual(resp.status_code, 200, f"Failed rendering {url}")
            html = resp.content.decode()
            self.assertIn('class="skip-link"', html)
            self.assertIn("Brygada+1918", html)
            self.assertNotIn("Fraunces", html)

    def test_evidentia_mind_post_renders_analysis(self):
        self._login()
        resp = self.client.post(reverse("dashboard:ai_document_analysis", args=["DOC-1001"]))
        self.assertEqual(resp.status_code, 200)
        self.assertContains(resp, "Executive Summary")

    def test_logout_clears_session(self):
        self._login()
        resp = self.client.post(reverse("dashboard:logout"))
        self.assertRedirects(resp, reverse("dashboard:login"))
        after = self.client.get(reverse("dashboard:index"))
        self.assertRedirects(after, reverse("dashboard:login"))
