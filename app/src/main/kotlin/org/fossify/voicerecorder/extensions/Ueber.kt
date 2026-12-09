package org.fossify.voicerecorder.extensions

import org.fossify.commons.activities.BaseSimpleActivity
import org.fossify.commons.helpers.LICENSE_ANDROID_LAME
import org.fossify.commons.helpers.LICENSE_AUDIO_RECORD_VIEW
import org.fossify.commons.helpers.LICENSE_AUTOFITTEXTVIEW
import org.fossify.commons.helpers.LICENSE_EVENT_BUS
import org.fossify.commons.models.FAQItem
import org.fossify.voicerecorder.BuildConfig
import org.fossify.voicerecorder.R

/**
 * Ueber-Seite der App (Lizenzen und FAQ wie bisher). Aufgerufen aus dem Menue der Hauptansicht und
 * aus dem Rosenweg-Abschnitt der Einstellungen (RosenwegEinstellungen.einbinden).
 */
fun BaseSimpleActivity.launchAbout() {
    val licenses = LICENSE_EVENT_BUS or
            LICENSE_AUDIO_RECORD_VIEW or
            LICENSE_ANDROID_LAME or
            LICENSE_AUTOFITTEXTVIEW

    val faqItems = arrayListOf(
        FAQItem(
            title = R.string.faq_1_title,
            text = R.string.faq_1_text
        ),
        FAQItem(
            title = org.fossify.commons.R.string.faq_9_title_commons,
            text = org.fossify.commons.R.string.faq_9_text_commons
        )
    )

    if (resources.getBoolean(org.fossify.commons.R.bool.is_google_play_build)) {
        faqItems.add(
            FAQItem(
                title = org.fossify.commons.R.string.faq_2_title_commons,
                text = org.fossify.commons.R.string.faq_2_text_commons
            )
        )
        faqItems.add(
            FAQItem(
                title = org.fossify.commons.R.string.faq_6_title_commons,
                text = org.fossify.commons.R.string.faq_6_text_commons
            )
        )
    }

    startAboutActivity(
        appNameId = R.string.app_name,
        licenseMask = licenses,
        versionName = BuildConfig.VERSION_NAME,
        faqItems = faqItems,
        showFAQBeforeMail = true
    )
}
