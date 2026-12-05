package eu.zkkn.android.kaktus;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;

import java.util.Date;

import eu.zkkn.android.kaktus.LastNotification.Notification;
import eu.zkkn.android.kaktus.fcm.FcmSubscriptionWorker;

//TODO: Migrate to DataStore

/**
 * App settings
 */
public class Preferences {

    /**
     * Boolean preference that indicates whether the device is subscribed to topic "notifications"
     */
    private static final String PREF_KEY_FCM_TOPIC_NOTIFICATIONS = "fcmTopicNotifications-1";

    /**
     * Time when was the last notification sent
     */
    private static final String PREF_KEY_LAST_NOTIFICATION_SENT_TIME = "lastNotificationDate";

    /**
     * Time when was the last notification received
     */
    private static final String PREF_KEY_LAST_NOTIFICATION_RECEIVED_TIME =
            "lastNotificationReceivedTime";

    /**
     * Text of the last received notification
     */
    private static final String PREF_KEY_LAST_NOTIFICATION_TEXT = "lastNotificationText";

    /**
     * URI for the last received notification
     */
    private static final String PREF_KEY_LAST_NOTIFICATION_URI = "lastNotificationUri";

    /**
     * Sender of the last received notification
     */
    private static final String PREF_KEY_LAST_NOTIFICATION_FROM = "lastNotificationFrom";

    private static final String PREF_KEY_PERIODIC_SUBSCRIPTION_REFRESH =
            "periodicSubscriptionRefresh-v" + FcmSubscriptionWorker.PERIODIC_WORK_VERSION;
    private static final String PREF_KEY_LAST_SUBSCRIPTION_REFRESH =
            "lastSubscriptionRefreshTime-v" + FcmSubscriptionWorker.PERIODIC_WORK_VERSION;

    // Keys of removed features. Their values may still be in the file on existing installations,
    // so these names must not be used for a new preference.
    private static final String PREF_KEY_FCM_TOKEN = "fcmToken";
    private static final String PREF_KEY_FCM_SENT_TOKEN_TO_SERVER = "fcmSentTokenToServer";
    private static final String PREF_KEY_SYNCHRONIZATION_STATUS = "synchronizationEnabled";
    private static final String PREF_KEY_LAST_FB_POST_DATE = "lastKaktusFbPostDate";
    private static final String PREF_KEY_LAST_FB_POST_TEXT = "lastKaktusFbPostText";
    private static final String PREF_KEY_LAST_FB_POST_IMAGE_URL = "lastKaktusFbPostImageUrl";
    private static final String PREF_KEY_FIRST = "firstCall-1";
    private static final String PREF_KEY_HIDE_DONATION = "hideDonation";
    private static final String PREF_KEY_HIDE_FACEBOOK_INFO = "hideLastKaktusFbPostInfo";


    private static volatile SharedPreferences sPreferences;

    /**
     * Initialize the preferences. Should be called from Application.onCreate().
     * @param context Context
     */
    public static void init(Context context) {
        if (sPreferences == null) {
            synchronized (Preferences.class) {
                if (sPreferences == null) {
                    sPreferences = PreferenceManager.getDefaultSharedPreferences(
                            context.getApplicationContext());
                }
            }
        }
    }

    private static SharedPreferences getPref(Context context) {
        if (sPreferences == null) {
            init(context);
        }
        return sPreferences;
    }

    public static void setSubscribedToNotifications(Context context, boolean isSubscribed) {
        getPref(context).edit().putBoolean(PREF_KEY_FCM_TOPIC_NOTIFICATIONS, isSubscribed).apply();
    }

    public static boolean isSubscribedToNotifications(Context context) {
        return getPref(context).getBoolean(PREF_KEY_FCM_TOPIC_NOTIFICATIONS, false);
    }

    public static void setLastNotification(Context context, Notification notification) {
        getPref(context).edit()
                .putLong(PREF_KEY_LAST_NOTIFICATION_SENT_TIME, notification.sent.getTime())
                .putLong(PREF_KEY_LAST_NOTIFICATION_RECEIVED_TIME, notification.received.getTime())
                .putString(PREF_KEY_LAST_NOTIFICATION_TEXT, notification.text)
                .putString(PREF_KEY_LAST_NOTIFICATION_URI, notification.uri)
                .putString(PREF_KEY_LAST_NOTIFICATION_FROM, notification.from)
                .apply();
    }

    public static Notification getLastNotification(Context context) {
        SharedPreferences preferences = getPref(context);
        long sentTimeMs = preferences.getLong(PREF_KEY_LAST_NOTIFICATION_SENT_TIME, 0);
        long receivedTimeMs = preferences.getLong(PREF_KEY_LAST_NOTIFICATION_RECEIVED_TIME, 0);
        String text = preferences.getString(PREF_KEY_LAST_NOTIFICATION_TEXT, null);
        String uri = preferences.getString(PREF_KEY_LAST_NOTIFICATION_URI, null);
        String from = preferences.getString(PREF_KEY_LAST_NOTIFICATION_FROM, null);

        // if there's no last notification
        if (sentTimeMs == 0 || TextUtils.isEmpty(text)) return null;

        return new Notification(new Date(sentTimeMs), new Date(receivedTimeMs), text, uri, from);
    }

    public static void setPeriodicSubscriptionRefresh(Context context) {
        getPref(context).edit().putLong(
                PREF_KEY_PERIODIC_SUBSCRIPTION_REFRESH, System.currentTimeMillis()).apply();
    }

    public static boolean isPeriodicSubscriptionRefreshEnabled(Context context) {
        return 0L != getPref(context).getLong(PREF_KEY_PERIODIC_SUBSCRIPTION_REFRESH, 0L);
    }

    public static void setLastSubscriptionRefresh(Context context) {
        getPref(context).edit().putLong(
                PREF_KEY_LAST_SUBSCRIPTION_REFRESH, System.currentTimeMillis()).apply();
    }

    public static long getLastSubscriptionRefreshTime(Context context) {
        return getPref(context).getLong(PREF_KEY_LAST_SUBSCRIPTION_REFRESH, 0L);
    }

}
