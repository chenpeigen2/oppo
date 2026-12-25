package com.android.systemui.keyguard;

import android.app.AlarmManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.drawable.Icon;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.media.MediaMetadata;
import android.net.Uri;
import android.os.Handler;
import android.os.Trace;
import android.service.notification.ZenModeConfig;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import androidx.slice.Slice;
import androidx.slice.SliceProvider;
import androidx.slice.builders.ListBuilder;
import androidx.slice.builders.SliceAction;
import androidx.slice.builders.impl.TemplateBuilderImpl;
import androidx.slice.core.SliceActionImpl;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.R;
import com.android.systemui.SystemUIAppComponentFactoryBase;
import com.android.systemui.application.ContentProviderContextAvailableCallback;
import com.android.systemui.application.ContentProviderContextInitializer;
import com.android.systemui.media.NotificationMediaManager;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.policy.NextAlarmController;
import com.android.systemui.statusbar.policy.NextAlarmControllerImpl;
import com.android.systemui.statusbar.policy.ZenModeController;
import com.android.systemui.statusbar.policy.ZenModeControllerImpl;
import com.android.systemui.util.wakelock.SettableWakeLock;
import com.android.systemui.util.wakelock.WakeLock;
import com.android.systemui.util.wakelock.WakeLockLogger;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class KeyguardSliceProvider extends SliceProvider implements NextAlarmController.NextAlarmChangeCallback, ZenModeController.Callback, StatusBarStateController.StateListener, ContentProviderContextInitializer {

    @VisibleForTesting
    static final int ALARM_VISIBILITY_HOURS = 12;
    public static final String KEYGUARD_ACTION_URI = "content://com.android.systemui.keyguard/action";
    public static final String KEYGUARD_DATE_URI = "content://com.android.systemui.keyguard/date";
    public static final String KEYGUARD_DND_URI = "content://com.android.systemui.keyguard/dnd";
    private static final String KEYGUARD_HEADER_URI = "content://com.android.systemui.keyguard/header";
    public static final String KEYGUARD_MEDIA_URI = "content://com.android.systemui.keyguard/media";
    public static final String KEYGUARD_NEXT_ALARM_URI = "content://com.android.systemui.keyguard/alarm";
    public static final String KEYGUARD_SLICE_URI = "content://com.android.systemui.keyguard/main";
    private static final String TAG = "KgdSliceProvider";
    private static KeyguardSliceProvider sInstance;
    public AlarmManager mAlarmManager;
    protected final Uri mAlarmUri;
    Handler mBgHandler;
    public ContentResolver mContentResolver;
    private ContentProviderContextAvailableCallback mContextAvailableCallback;
    private final Date mCurrentTime = new Date();
    private DateFormat mDateFormat;
    private String mDatePattern;
    protected final Uri mDateUri;
    protected final Uri mDndUri;
    public DozeParameters mDozeParameters;
    protected boolean mDozing;
    private final Handler mHandler;
    protected final Uri mHeaderUri;

    @VisibleForTesting
    final BroadcastReceiver mIntentReceiver;
    public KeyguardBypassController mKeyguardBypassController;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;

    @VisibleForTesting
    final KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCallback;
    private String mLastText;
    private CharSequence mMediaArtist;
    private final Handler mMediaHandler;
    private boolean mMediaIsVisible;
    public NotificationMediaManager mMediaManager;
    private CharSequence mMediaTitle;
    protected final Uri mMediaUri;

    @VisibleForTesting
    protected SettableWakeLock mMediaWakeLock;
    private String mNextAlarm;
    public NextAlarmController mNextAlarmController;
    private AlarmManager.AlarmClockInfo mNextAlarmInfo;
    private PendingIntent mPendingIntent;
    private boolean mRegistered;
    protected final Uri mSliceUri;
    private int mStatusBarState;
    public StatusBarStateController mStatusBarStateController;
    private final AlarmManager.OnAlarmListener mUpdateNextAlarm;
    UserTracker mUserTracker;
    WakeLockLogger mWakeLockLogger;
    public ZenModeController mZenModeController;
    private static final StyleSpan BOLD_STYLE = new StyleSpan(1);
    private static final Object sInstanceLock = new Object();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.KeyguardSliceProvider$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 extends BroadcastReceiver {
        public AnonymousClass1() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (!"android.intent.action.DATE_CHANGED".equals(action)) {
                if ("android.intent.action.LOCALE_CHANGED".equals(action)) {
                    synchronized (this) {
                        KeyguardSliceProvider.this.cleanDateFormatLocked();
                    }
                    return;
                }
                return;
            }
            Handler handler = KeyguardSliceProvider.this.mBgHandler;
            if (handler != null) {
                KeyguardSliceProvider$$ExternalSyntheticLambda2 keyguardSliceProvider$$ExternalSyntheticLambda2 = new KeyguardSliceProvider$$ExternalSyntheticLambda2(1);
                keyguardSliceProvider$$ExternalSyntheticLambda2.f$0 = this;
                VarHandle.storeStoreFence();
                handler.post(keyguardSliceProvider$$ExternalSyntheticLambda2);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.KeyguardSliceProvider$2, reason: invalid class name */
    public final class AnonymousClass2 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ KeyguardSliceProvider this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTimeChanged() {
            synchronized (this) {
                this.this$0.updateClockLocked();
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTimeZoneChanged(TimeZone timeZone) {
            synchronized (this) {
                this.this$0.cleanDateFormatLocked();
            }
        }
    }

    public KeyguardSliceProvider() {
        KeyguardSliceProvider$$ExternalSyntheticLambda3 keyguardSliceProvider$$ExternalSyntheticLambda3 = new KeyguardSliceProvider$$ExternalSyntheticLambda3();
        keyguardSliceProvider$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateNextAlarm = keyguardSliceProvider$$ExternalSyntheticLambda3;
        this.mIntentReceiver = new AnonymousClass1();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateMonitorCallback = anonymousClass2;
        this.mHandler = new Handler();
        this.mMediaHandler = new Handler();
        this.mSliceUri = Uri.parse(KEYGUARD_SLICE_URI);
        this.mHeaderUri = Uri.parse(KEYGUARD_HEADER_URI);
        this.mDateUri = Uri.parse(KEYGUARD_DATE_URI);
        this.mAlarmUri = Uri.parse(KEYGUARD_NEXT_ALARM_URI);
        this.mDndUri = Uri.parse(KEYGUARD_DND_URI);
        this.mMediaUri = Uri.parse(KEYGUARD_MEDIA_URI);
    }

    public static KeyguardSliceProvider getAttachedInstance() {
        return sInstance;
    }

    private ListBuilder getListBuilder() {
        try {
            return new ListBuilder(getContext(), this.mSliceUri);
        } catch (NullPointerException e) {
            KgdLogUtil.e(TAG, "getListBuilder null object exception", e);
            return null;
        } catch (Exception e2) {
            KgdLogUtil.e(TAG, "getListBuilder exception", e2);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$notifyChange$2() {
        try {
            this.mContentResolver.notifyChange(this.mSliceUri, null);
        } catch (Exception e) {
            Log.e(TAG, "Error on mContentResolver.notifyChange()", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onPrimaryMetadataOrStateChanged$1(MediaMetadata mediaMetadata, int i) {
        synchronized (this) {
            updateMediaStateLocked(mediaMetadata, i);
            this.mMediaWakeLock.setAcquired(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerClockUpdate$0(IntentFilter intentFilter) {
        getContext().registerReceiver(this.mIntentReceiver, intentFilter, null, null);
    }

    private void updateMediaStateLocked(MediaMetadata mediaMetadata, int i) throws Resources.NotFoundException {
        CharSequence text;
        boolean zIsPlayingState = NotificationMediaManager.isPlayingState(i);
        if (mediaMetadata != null) {
            text = mediaMetadata.getText("android.media.metadata.TITLE");
            if (TextUtils.isEmpty(text)) {
                text = getContext().getResources().getString(R.string.music_controls_no_title);
            }
        } else {
            text = null;
        }
        CharSequence text2 = mediaMetadata != null ? mediaMetadata.getText("android.media.metadata.ARTIST") : null;
        if (zIsPlayingState == this.mMediaIsVisible && TextUtils.equals(text, this.mMediaTitle) && TextUtils.equals(text2, this.mMediaArtist)) {
            return;
        }
        this.mMediaTitle = text;
        this.mMediaArtist = text2;
        this.mMediaIsVisible = zIsPlayingState;
        notifyChange();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateNextAlarm() {
        synchronized (this) {
            try {
                if (withinNHoursLocked(this.mNextAlarmInfo, 12)) {
                    this.mNextAlarm = android.text.format.DateFormat.format(android.text.format.DateFormat.is24HourFormat(getContext(), this.mUserTracker.getUserId()) ? "HH:mm" : "h:mm", this.mNextAlarmInfo.getTriggerTime()).toString();
                } else {
                    this.mNextAlarm = "";
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        notifyChange();
    }

    private boolean withinNHoursLocked(AlarmManager.AlarmClockInfo alarmClockInfo, int i) {
        if (alarmClockInfo == null) {
            return false;
        }
        return this.mNextAlarmInfo.getTriggerTime() <= TimeUnit.HOURS.toMillis((long) i) + System.currentTimeMillis();
    }

    public void addMediaLocked(ListBuilder listBuilder) {
        if (TextUtils.isEmpty(this.mMediaTitle)) {
            return;
        }
        Uri uri = this.mHeaderUri;
        ListBuilder.HeaderBuilder headerBuilder = new ListBuilder.HeaderBuilder();
        headerBuilder.mUri = uri;
        VarHandle.storeStoreFence();
        listBuilder.setHeader(headerBuilder.setTitle(this.mMediaTitle));
        if (TextUtils.isEmpty(this.mMediaArtist)) {
            return;
        }
        ListBuilder.RowBuilder rowBuilder = new ListBuilder.RowBuilder(this.mMediaUri);
        rowBuilder.setTitle(this.mMediaArtist);
        NotificationMediaManager notificationMediaManager = this.mMediaManager;
        Icon mediaIcon = notificationMediaManager == null ? null : notificationMediaManager.getMediaIcon();
        IconCompat iconCompatCreateFromIcon = mediaIcon != null ? IconCompat.createFromIcon(mediaIcon, getContext()) : null;
        if (iconCompatCreateFromIcon != null) {
            rowBuilder.addEndItem(iconCompatCreateFromIcon);
        }
        listBuilder.mImpl.addRow(rowBuilder);
    }

    public void addNextAlarmLocked(ListBuilder listBuilder) {
        if (TextUtils.isEmpty(this.mNextAlarm)) {
            return;
        }
        IconCompat iconCompatCreateWithResource = IconCompat.createWithResource(R.drawable.ic_access_alarms_big, getContext());
        ListBuilder.RowBuilder title = new ListBuilder.RowBuilder(this.mAlarmUri).setTitle(this.mNextAlarm);
        title.addEndItem(iconCompatCreateWithResource);
        listBuilder.mImpl.addRow(title);
    }

    public void addPrimaryActionLocked(ListBuilder listBuilder) {
        IconCompat iconCompatCreateWithResource = IconCompat.createWithResource(R.drawable.ic_access_alarms_big, getContext());
        PendingIntent pendingIntent = this.mPendingIntent;
        String str = this.mLastText;
        SliceAction sliceAction = new SliceAction();
        SliceActionImpl sliceActionImpl = new SliceActionImpl(pendingIntent, iconCompatCreateWithResource, 0, str);
        sliceAction.mSliceAction = sliceActionImpl;
        VarHandle.storeStoreFence();
        sliceActionImpl.setActivity(true);
        listBuilder.mImpl.addRow(new ListBuilder.RowBuilder(Uri.parse(KEYGUARD_ACTION_URI)).setPrimaryAction(sliceAction));
    }

    public void addZenModeLocked(ListBuilder listBuilder) {
        if (isDndOn()) {
            ListBuilder.RowBuilder contentDescription = new ListBuilder.RowBuilder(this.mDndUri).setContentDescription(getContext().getResources().getString(R.string.accessibility_quick_settings_dnd));
            contentDescription.addEndItem(IconCompat.createWithResource(R.drawable.stat_sys_dnd, getContext()));
            listBuilder.mImpl.addRow(contentDescription);
        }
    }

    @VisibleForTesting
    public void cleanDateFormatLocked() {
        this.mDateFormat = null;
    }

    public String getFormattedDateLocked() {
        if (this.mDateFormat == null) {
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(this.mDatePattern, Locale.getDefault());
            instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_BEGINNING_OF_SENTENCE);
            this.mDateFormat = instanceForSkeleton;
        }
        this.mCurrentTime.setTime(System.currentTimeMillis());
        return this.mDateFormat.format(this.mCurrentTime);
    }

    public boolean isDndOn() {
        return this.mZenModeController.getZen() != 0;
    }

    @VisibleForTesting
    public boolean isRegistered() {
        boolean z;
        synchronized (this) {
            z = this.mRegistered;
        }
        return z;
    }

    public boolean needsMediaLocked() {
        KeyguardBypassController keyguardBypassController = this.mKeyguardBypassController;
        return !TextUtils.isEmpty(this.mMediaTitle) && this.mMediaIsVisible && (this.mDozing || (keyguardBypassController != null && keyguardBypassController.getBypassEnabled() && this.mDozeParameters.getAlwaysOn()) || (this.mStatusBarState == 0 && this.mMediaIsVisible));
    }

    public void notifyChange() {
        Handler handler = this.mBgHandler;
        if (handler != null) {
            KeyguardSliceProvider$$ExternalSyntheticLambda2 keyguardSliceProvider$$ExternalSyntheticLambda2 = new KeyguardSliceProvider$$ExternalSyntheticLambda2(0);
            keyguardSliceProvider$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(keyguardSliceProvider$$ExternalSyntheticLambda2);
        }
    }

    @Override // androidx.slice.SliceProvider
    public Slice onBindSlice(Uri uri) {
        try {
            Trace.beginSection("KeyguardSliceProvider#onBindSlice");
            synchronized (this) {
                ListBuilder listBuilder = getListBuilder();
                if (listBuilder == null && (listBuilder = getListBuilder()) == null) {
                    return null;
                }
                if (needsMediaLocked()) {
                    addMediaLocked(listBuilder);
                } else {
                    listBuilder.mImpl.addRow(new ListBuilder.RowBuilder(this.mDateUri).setTitle(this.mLastText));
                }
                addNextAlarmLocked(listBuilder);
                addZenModeLocked(listBuilder);
                addPrimaryActionLocked(listBuilder);
                return ((TemplateBuilderImpl) listBuilder.mImpl).build();
            }
        } catch (IllegalStateException e) {
            Log.w(TAG, "Could not initialize slice", e);
            return null;
        } finally {
            Trace.endSection();
        }
    }

    @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
    public void onConfigChanged(ZenModeConfig zenModeConfig) {
        notifyChange();
    }

    @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
    public /* bridge */ /* synthetic */ void onConsolidatedPolicyChanged(NotificationManager.Policy policy) {
    }

    @Override // androidx.slice.SliceProvider
    public boolean onCreateSliceProvider() {
        ((SystemUIAppComponentFactoryBase.C11771) this.mContextAvailableCallback).onContextAvailable(getContext());
        if (this.mKeyguardUpdateMonitor == null && LogUtil.getNormalDebug()) {
            KgdLogUtil.d(TAG, "there is something error when performing dependency injection");
        }
        if (this.mMediaManager == null) {
            Log.e(TAG, "Dagger injection failed, cannot start. See any above warnings with string: \"No injector for class\"");
            return false;
        }
        Context context = getContext();
        this.mMediaWakeLock = new SettableWakeLock(WakeLock.wrap(WakeLock.createWakeLockInner(context, "media", 1), this.mWakeLockLogger, 20000L), "media");
        synchronized (sInstanceLock) {
            try {
                KeyguardSliceProvider keyguardSliceProvider = sInstance;
                if (keyguardSliceProvider != null) {
                    keyguardSliceProvider.onDestroy();
                }
                this.mDatePattern = getContext().getString(R.string.system_ui_aod_date_pattern);
                this.mPendingIntent = PendingIntent.getActivity(getContext(), 0, new Intent(getContext(), (Class<?>) KeyguardSliceProvider.class), 67108864);
                StatusBarStateController statusBarStateController = this.mStatusBarStateController;
                if (statusBarStateController != null) {
                    statusBarStateController.addCallback(this);
                }
                NextAlarmController nextAlarmController = this.mNextAlarmController;
                if (nextAlarmController != null) {
                    ((NextAlarmControllerImpl) nextAlarmController).addCallback(this);
                }
                ZenModeController zenModeController = this.mZenModeController;
                if (zenModeController != null) {
                    ((ZenModeControllerImpl) zenModeController).addCallback(this);
                }
                sInstance = this;
                registerClockUpdate();
                updateClockLocked();
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    @VisibleForTesting
    public void onDestroy() {
        synchronized (sInstanceLock) {
            try {
                ((NextAlarmControllerImpl) this.mNextAlarmController).removeCallback(this);
                ((ZenModeControllerImpl) this.mZenModeController).removeCallback(this);
                this.mMediaWakeLock.setAcquired(false);
                this.mAlarmManager.cancel(this.mUpdateNextAlarm);
                if (this.mRegistered) {
                    this.mRegistered = false;
                    this.mKeyguardUpdateMonitor.removeCallback(this.mKeyguardUpdateMonitorCallback);
                    getContext().unregisterReceiver(this.mIntentReceiver);
                }
                sInstance = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public void onDozingChanged(boolean z) {
        boolean z2;
        synchronized (this) {
            boolean zNeedsMediaLocked = needsMediaLocked();
            this.mDozing = z;
            z2 = zNeedsMediaLocked != needsMediaLocked();
        }
        if (z2) {
            notifyChange();
        }
    }

    @Override // com.android.systemui.statusbar.policy.NextAlarmController.NextAlarmChangeCallback
    public void onNextAlarmChanged(AlarmManager.AlarmClockInfo alarmClockInfo) {
        synchronized (this) {
            try {
                this.mNextAlarmInfo = alarmClockInfo;
                this.mAlarmManager.cancel(this.mUpdateNextAlarm);
                AlarmManager.AlarmClockInfo alarmClockInfo2 = this.mNextAlarmInfo;
                long triggerTime = alarmClockInfo2 == null ? -1L : alarmClockInfo2.getTriggerTime() - 43200000;
                if (triggerTime > 0) {
                    this.mAlarmManager.setExact(1, triggerTime, "lock_screen_next_alarm", this.mUpdateNextAlarm, this.mHandler);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        updateNextAlarm();
    }

    public void onPrimaryMetadataOrStateChanged(MediaMetadata mediaMetadata, int i) {
        synchronized (this) {
            try {
                boolean zIsPlayingState = NotificationMediaManager.isPlayingState(i);
                this.mMediaHandler.removeCallbacksAndMessages(null);
                if (!this.mMediaIsVisible || zIsPlayingState || this.mStatusBarState == 0) {
                    this.mMediaWakeLock.setAcquired(false);
                    updateMediaStateLocked(mediaMetadata, i);
                } else {
                    this.mMediaWakeLock.setAcquired(true);
                    Handler handler = this.mMediaHandler;
                    KeyguardSliceProvider$$ExternalSyntheticLambda0 keyguardSliceProvider$$ExternalSyntheticLambda0 = new KeyguardSliceProvider$$ExternalSyntheticLambda0();
                    keyguardSliceProvider$$ExternalSyntheticLambda0.f$0 = this;
                    keyguardSliceProvider$$ExternalSyntheticLambda0.f$1 = mediaMetadata;
                    keyguardSliceProvider$$ExternalSyntheticLambda0.f$2 = i;
                    VarHandle.storeStoreFence();
                    handler.postDelayed(keyguardSliceProvider$$ExternalSyntheticLambda0, 2000L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public void onStateChanged(int i) {
        boolean z;
        synchronized (this) {
            boolean zNeedsMediaLocked = needsMediaLocked();
            this.mStatusBarState = i;
            z = zNeedsMediaLocked != needsMediaLocked();
        }
        if (z) {
            notifyChange();
        }
    }

    @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
    public /* bridge */ /* synthetic */ void onZenAvailableChanged(boolean z) {
    }

    @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
    public void onZenChanged(int i) {
        notifyChange();
    }

    @VisibleForTesting
    public void registerClockUpdate() {
        synchronized (this) {
            try {
                if (this.mRegistered) {
                    return;
                }
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.DATE_CHANGED");
                intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
                Handler handler = this.mBgHandler;
                if (handler != null) {
                    KeyguardSliceProvider$$ExternalSyntheticLambda1 keyguardSliceProvider$$ExternalSyntheticLambda1 = new KeyguardSliceProvider$$ExternalSyntheticLambda1();
                    keyguardSliceProvider$$ExternalSyntheticLambda1.f$0 = this;
                    keyguardSliceProvider$$ExternalSyntheticLambda1.f$1 = intentFilter;
                    VarHandle.storeStoreFence();
                    handler.post(keyguardSliceProvider$$ExternalSyntheticLambda1);
                }
                KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
                if (keyguardUpdateMonitor != null) {
                    keyguardUpdateMonitor.registerCallback(this.mKeyguardUpdateMonitorCallback);
                }
                this.mRegistered = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.application.ContentProviderContextInitializer
    public void setContextAvailableCallback(ContentProviderContextAvailableCallback contentProviderContextAvailableCallback) {
        this.mContextAvailableCallback = contentProviderContextAvailableCallback;
    }

    public void updateClockLocked() {
        String formattedDateLocked = getFormattedDateLocked();
        if (formattedDateLocked.equals(this.mLastText)) {
            return;
        }
        this.mLastText = formattedDateLocked;
        notifyChange();
    }

    @Override // com.android.systemui.statusbar.policy.ZenModeController.Callback
    public /* bridge */ /* synthetic */ void onNextAlarmChanged() {
    }
}
