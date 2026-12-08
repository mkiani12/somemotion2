package live.shahin.helper

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.google.android.gms.auth.api.phone.SmsRetriever
import com.google.android.gms.common.api.CommonStatusCodes
import com.google.android.gms.common.api.Status

/**
 * Receives the SMS Retriever result (zero-tap: the OTP SMS must contain the
 * app's 11-char hash — see shahin-dashboard/.claude/skills/otp-sms-autofill)
 * and hands the raw message to the caller.
 *
 * The callback is a constructor lambda on purpose: the [Context] passed to
 * [onReceive] for dynamically-registered receivers is a restricted wrapper,
 * NOT the Activity — casting it (the previous approach) always failed silently.
 */
class SmsBroadcastReceiver(private val onOtpSms: (String) -> Unit) : BroadcastReceiver() {

    override fun onReceive(context: Context?, intent: Intent) {
        if (intent.action != SmsRetriever.SMS_RETRIEVED_ACTION) return
        val extras = intent.extras ?: return

        @Suppress("DEPRECATION")
        val status = extras.get(SmsRetriever.EXTRA_STATUS) as? Status ?: return
        if (status.statusCode != CommonStatusCodes.SUCCESS) return

        val message = extras.getString(SmsRetriever.EXTRA_SMS_MESSAGE) ?: return
        onOtpSms(message)
    }
}
