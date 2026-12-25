package com.android.wm.shell.bubbles;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.app.TaskInfo;
import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.logging.InstanceId;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.BubbleIconFactory;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.users.UserType;
import com.android.wm.shell.bubbles.BubbleViewInfoTask;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.bubbles.bar.BubbleBarExpandedView;
import com.android.wm.shell.bubbles.bar.BubbleBarLayerView;
import com.android.wm.shell.bubbles.model.BubbleIcon;
import com.android.wm.shell.bubbles.transitions.BubbleTransitions;
import com.android.wm.shell.common.ComponentUtils;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.shared.bubbles.BubbleInfo;
import com.android.wm.shell.shared.bubbles.ParcelableFlyoutMessage;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.taskview.TaskView;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class Bubble implements BubbleViewProvider {
    public static final String KEY_APP_BUBBLE = "key_app_bubble";
    public static final String KEY_NOTE_BUBBLE = "key_note_bubble";
    private static final String TAG = "Bubble";
    private String mAppName;
    private int mAppUid;
    private BitmapInfo mBadgeBitmap;

    @Nullable
    private BubbleBarExpandedView mBubbleBarExpandedView;
    private BubbleIcon mBubbleIcon;

    @Nullable
    private Bubbles.BubbleMetadataFlagListener mBubbleMetadataFlagListener;

    @Nullable
    private BubbleTaskView mBubbleTaskView;

    @Nullable
    private String mChannelId;

    @Nullable
    private IBinder mClientToken;

    @Nullable
    private BubbleTransitions.BubbleTransition mCurrentTransition;

    @Nullable
    private PendingIntent mDeleteIntent;
    private int mDesiredHeight;
    private int mDesiredHeightResId;
    private int mDotColor;

    @Nullable
    private BubbleExpandedView mExpandedView;
    private int mFlags;
    private FlyoutMessage mFlyoutMessage;

    @Nullable
    private final String mGroupKey;
    private boolean mHasLauncherCategory;

    @Nullable
    private Icon mIcon;

    @Nullable
    private BadgedImageView mIconView;
    private boolean mInflateSynchronously;

    @Nullable
    private BubbleViewInfoTask mInflationTask;

    @Nullable
    private InstanceId mInstanceId;

    @Nullable
    private Intent mIntent;
    private boolean mIsBubble;
    private boolean mIsCleanupDeferred;
    private boolean mIsDismissable;
    private boolean mIsImportantConversation;
    private boolean mIsPendingRemoval;
    private boolean mIsTaskValidToBubbleOnSmallScreen;
    private boolean mIsTextChanged;
    private final String mKey;
    private long mLastAccessed;
    private long mLastUpdated;

    @Nullable
    private final LocusId mLocusId;
    private String mMetadataShortcutId;
    private int mNotificationId;

    @NonNull
    private String mPackageName;

    @Nullable
    private PendingIntent mPendingIntent;
    private boolean mPendingIntentActive;

    @Nullable
    private PendingIntent.CancelListener mPendingIntentCancelListener;
    private boolean mPendingIntentCanceled;
    private BitmapInfo mRawBadgeBitmap;
    private ShortcutInfo mShortcutInfo;
    private boolean mShouldSuppressNotificationDot;
    private boolean mShouldSuppressNotificationList;
    private boolean mShouldSuppressPeek;
    private boolean mShowBubbleUpdateDot;
    private boolean mSuppressFlyout;
    private int mTaskId;

    @Nullable
    private String mTitle;
    private final BubbleType mType;

    @NonNull
    private UserHandle mUser;
    private UserType mUserType;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public enum BubbleType {
        TYPE_CHAT,
        TYPE_NOTE,
        TYPE_SHORTCUT,
        TYPE_APP
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class FlyoutMessage {

        @Nullable
        public boolean isGroupChat;

        @Nullable
        public CharSequence message;

        @Nullable
        public Drawable senderAvatar;

        @Nullable
        public Icon senderIcon;

        @Nullable
        public CharSequence senderName;
    }

    public Bubble(@NonNull String str, @NonNull ShortcutInfo shortcutInfo, int i, int i2, @Nullable String str2, int i3, @Nullable String str3, boolean z, Bubbles.BubbleMetadataFlagListener bubbleMetadataFlagListener) {
        this.mShowBubbleUpdateDot = true;
        this.mIsTaskValidToBubbleOnSmallScreen = true;
        this.mAppUid = -1;
        this.mIsCleanupDeferred = false;
        Objects.requireNonNull(str);
        Objects.requireNonNull(shortcutInfo);
        this.mMetadataShortcutId = shortcutInfo.getId();
        this.mShortcutInfo = shortcutInfo;
        this.mKey = str;
        this.mGroupKey = null;
        this.mLocusId = str3 != null ? new LocusId(str3) : null;
        this.mIsDismissable = z;
        this.mFlags = 0;
        this.mUser = shortcutInfo.getUserHandle();
        this.mPackageName = shortcutInfo.getPackage();
        this.mIcon = shortcutInfo.getIcon();
        this.mDesiredHeight = i;
        this.mDesiredHeightResId = i2;
        this.mTitle = str2;
        this.mShowBubbleUpdateDot = false;
        this.mTaskId = i3;
        this.mBubbleMetadataFlagListener = bubbleMetadataFlagListener;
        this.mType = BubbleType.TYPE_CHAT;
        this.mHasLauncherCategory = false;
    }

    private void cleanupExpandedView(boolean z) {
        setIsCleanupDeferred(false);
        BubbleExpandedView bubbleExpandedView = this.mExpandedView;
        if (bubbleExpandedView != null) {
            bubbleExpandedView.cleanUpExpandedState();
            this.mExpandedView = null;
        }
        BubbleBarExpandedView bubbleBarExpandedView = this.mBubbleBarExpandedView;
        if (bubbleBarExpandedView != null) {
            bubbleBarExpandedView.cleanUpExpandedState();
            this.mBubbleBarExpandedView = null;
        }
        if (z) {
            cleanupTaskView();
        }
        PendingIntent pendingIntent = this.mPendingIntent;
        if (pendingIntent != null) {
            pendingIntent.unregisterCancelListener(this.mPendingIntentCancelListener);
        }
        this.mPendingIntentActive = false;
    }

    public static Bubble createAppBubble(Intent intent, UserHandle userHandle, @Nullable Icon icon) {
        return new Bubble(intent, userHandle, icon, BubbleType.TYPE_APP, getAppBubbleKeyForApp(ComponentUtils.getPackageName(intent), userHandle));
    }

    public static Bubble createClientControlledAppBubble(Intent intent, UserHandle userHandle, @Nullable Icon icon, IBinder iBinder) {
        Bubble bubble = new Bubble(intent, userHandle, icon, BubbleType.TYPE_APP, getAppBubbleKeyForApp(ComponentUtils.getPackageName(intent), userHandle));
        bubble.mClientToken = iBinder;
        return bubble;
    }

    public static Bubble createNotesBubble(Intent intent, UserHandle userHandle, @Nullable Icon icon) {
        return new Bubble(intent, userHandle, icon, BubbleType.TYPE_NOTE, getNoteBubbleKeyForApp(intent.getPackage(), userHandle));
    }

    public static Bubble createShortcutBubble(ShortcutInfo shortcutInfo) {
        return new Bubble(shortcutInfo);
    }

    public static Bubble createTaskBubble(TaskInfo taskInfo, UserHandle userHandle, @Nullable Icon icon) {
        return new Bubble(taskInfo, userHandle, icon, getAppBubbleKeyForTask(taskInfo));
    }

    @NonNull
    public static FlyoutMessage extractFlyoutMessage(BubbleEntry bubbleEntry) {
        Objects.requireNonNull(bubbleEntry);
        Notification notification = bubbleEntry.getStatusBarNotification().getNotification();
        Class notificationStyle = notification.getNotificationStyle();
        FlyoutMessage flyoutMessage = new FlyoutMessage();
        flyoutMessage.isGroupChat = notification.extras.getBoolean("android.isGroupConversation");
        try {
            if (Notification.BigTextStyle.class.equals(notificationStyle)) {
                CharSequence charSequence = notification.extras.getCharSequence("android.bigText");
                if (TextUtils.isEmpty(charSequence)) {
                    charSequence = notification.extras.getCharSequence("android.text");
                }
                flyoutMessage.message = charSequence;
                return flyoutMessage;
            }
            if (Notification.MessagingStyle.class.equals(notificationStyle)) {
                Notification.MessagingStyle.Message messageFindLatestIncomingMessage = Notification.MessagingStyle.findLatestIncomingMessage(Notification.MessagingStyle.Message.getMessagesFromBundleArray((Parcelable[]) notification.extras.get("android.messages")));
                if (messageFindLatestIncomingMessage != null) {
                    flyoutMessage.message = messageFindLatestIncomingMessage.getText();
                    Person senderPerson = messageFindLatestIncomingMessage.getSenderPerson();
                    flyoutMessage.senderName = senderPerson != null ? senderPerson.getName() : null;
                    flyoutMessage.senderAvatar = null;
                    flyoutMessage.senderIcon = senderPerson != null ? senderPerson.getIcon() : null;
                    return flyoutMessage;
                }
            } else if (Notification.InboxStyle.class.equals(notificationStyle)) {
                CharSequence[] charSequenceArray = notification.extras.getCharSequenceArray("android.textLines");
                if (charSequenceArray != null && charSequenceArray.length > 0) {
                    flyoutMessage.message = charSequenceArray[charSequenceArray.length - 1];
                    return flyoutMessage;
                }
            } else if (!Notification.MediaStyle.class.equals(notificationStyle)) {
                flyoutMessage.message = notification.extras.getCharSequence("android.text");
                return flyoutMessage;
            }
            return flyoutMessage;
        } catch (ArrayIndexOutOfBoundsException | ClassCastException | NullPointerException e) {
            e.printStackTrace();
            return flyoutMessage;
        }
    }

    public static String getAppBubbleKeyForApp(String str, UserHandle userHandle) {
        Objects.requireNonNull(str);
        Objects.requireNonNull(userHandle);
        return "key_app_bubble:" + userHandle.getIdentifier() + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + str;
    }

    public static String getAppBubbleKeyForTask(TaskInfo taskInfo) {
        Objects.requireNonNull(taskInfo);
        return "key_app_bubble:" + taskInfo.taskId;
    }

    public static String getBubbleKeyForShortcut(ShortcutInfo shortcutInfo) {
        return shortcutInfo.getPackage() + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + shortcutInfo.getUserId() + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + shortcutInfo.getId();
    }

    private int getDimenForPackageUser(Context context, int i, String str, int i2) {
        if (str != null) {
            if (i2 == -1) {
                i2 = 0;
            }
            try {
                return context.createContextAsUser(UserHandle.of(i2), 0).getPackageManager().getResourcesForApplication(str).getDimensionPixelSize(i);
            } catch (PackageManager.NameNotFoundException unused) {
            } catch (Resources.NotFoundException e) {
                Log.e(TAG, "Couldn't find desired height res id", e);
            }
        }
        return 0;
    }

    public static String getNoteBubbleKeyForApp(String str, UserHandle userHandle) {
        Objects.requireNonNull(str);
        Objects.requireNonNull(userHandle);
        return "key_note_bubble:" + userHandle.getIdentifier() + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + str;
    }

    @Nullable
    private ParcelableFlyoutMessage getParcelableFlyoutMessage() {
        if (this.mFlyoutMessage == null || !showFlyout()) {
            return null;
        }
        FlyoutMessage flyoutMessage = this.mFlyoutMessage;
        Icon icon = flyoutMessage.isGroupChat ? flyoutMessage.senderIcon : null;
        CharSequence charSequence = flyoutMessage.senderName;
        String string = charSequence == null ? null : charSequence.toString();
        CharSequence charSequence2 = this.mFlyoutMessage.message;
        return new ParcelableFlyoutMessage(icon, string, charSequence2 != null ? charSequence2.toString() : null);
    }

    @Nullable
    private static String getTitle(@NonNull BubbleEntry bubbleEntry) {
        CharSequence charSequence = bubbleEntry.getStatusBarNotification().getNotification().extras.getCharSequence("android.title");
        if (charSequence == null) {
            return null;
        }
        return charSequence.toString();
    }

    private int getUid(Context context) {
        int i = this.mAppUid;
        if (i != -1) {
            return i;
        }
        PackageManager packageManagerForUser = BubbleController.getPackageManagerForUser(context, this.mUser.getIdentifier());
        if (packageManagerForUser == null) {
            return -1;
        }
        try {
            return packageManagerForUser.getApplicationInfo(this.mShortcutInfo.getPackage(), 0).uid;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(TAG, "cannot find uid", e);
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Bubbles.PendingIntentCanceledListener pendingIntentCanceledListener) {
        pendingIntentCanceledListener.onPendingIntentCanceled(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(Executor executor, Bubbles.PendingIntentCanceledListener pendingIntentCanceledListener, PendingIntent pendingIntent) {
        PendingIntent pendingIntent2 = this.mPendingIntent;
        if (pendingIntent2 != null) {
            pendingIntent2.unregisterCancelListener(this.mPendingIntentCancelListener);
        }
        Bubble$$ExternalSyntheticLambda1 bubble$$ExternalSyntheticLambda1 = new Bubble$$ExternalSyntheticLambda1();
        bubble$$ExternalSyntheticLambda1.f$0 = this;
        bubble$$ExternalSyntheticLambda1.f$1 = pendingIntentCanceledListener;
        VarHandle.storeStoreFence();
        executor.execute(bubble$$ExternalSyntheticLambda1);
    }

    private boolean shouldSuppressNotification() {
        return isEnabled(2);
    }

    public BubbleInfo asBubbleBarBubble() {
        return new BubbleInfo(getKey(), getFlags(), getShortcutId(), getIcon(), getUser().getIdentifier(), getPackageName(), getTitle(), getAppName(), isImportantConversation(), getParcelableFlyoutMessage(), isApp(), isChat(), this.mUserType);
    }

    public void cleanupTaskView() {
        BubbleTaskView bubbleTaskView = this.mBubbleTaskView;
        if (bubbleTaskView != null) {
            bubbleTaskView.cleanup();
            this.mBubbleTaskView = null;
        }
        this.mTaskId = -1;
    }

    public void cleanupViews(boolean z) {
        BubbleLog.d("Bubble.cleanupViews() key=%s cleanupTaskView=%b", getKey(), Boolean.valueOf(z));
        cleanupExpandedView(z);
        this.mIconView = null;
    }

    public void disable(int i) {
        this.mFlags = (~i) & this.mFlags;
    }

    public void dump(@NonNull PrintWriter printWriter) {
        printWriter.print("key: ");
        printWriter.println(this.mKey);
        printWriter.print("  showInShade:   ");
        printWriter.println(showInShade());
        printWriter.print("  showDot:       ");
        printWriter.println(showDot());
        printWriter.print("  showFlyout:    ");
        printWriter.println(showFlyout());
        printWriter.print("  lastActivity:  ");
        printWriter.println(getLastActivity());
        printWriter.print("  desiredHeight: ");
        printWriter.println(getDesiredHeightString());
        printWriter.print("  suppressNotif: ");
        printWriter.println(shouldSuppressNotification());
        printWriter.print("  autoExpand:    ");
        printWriter.println(shouldAutoExpand());
        printWriter.print("  isDismissable: ");
        printWriter.println(this.mIsDismissable);
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  bubbleMetadataFlagListener null?: "), this.mBubbleMetadataFlagListener == null, printWriter, "  mCurrentTransition null?: "), this.mCurrentTransition == null, printWriter, "  isConvertingToBar: ");
        sbM.append(isConvertingToBar());
        printWriter.println(sbM.toString());
        printWriter.println("  isConvertingToFloating: " + isConvertingToFloating());
        OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  isCleanupDeferred: "), this.mIsCleanupDeferred, printWriter);
        BubbleExpandedView bubbleExpandedView = this.mExpandedView;
        if (bubbleExpandedView != null) {
            bubbleExpandedView.dump(printWriter, "  ");
        }
        BubbleBarExpandedView bubbleBarExpandedView = this.mBubbleBarExpandedView;
        if (bubbleBarExpandedView != null) {
            bubbleBarExpandedView.dump(printWriter, "  ");
        }
    }

    public void enable(int i) {
        this.mFlags = i | this.mFlags;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Bubble) {
            return Objects.equals(this.mKey, ((Bubble) obj).mKey);
        }
        return false;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public BitmapInfo getAppBadge() {
        return this.mBadgeBitmap;
    }

    @Nullable
    public String getAppName() {
        return this.mAppName;
    }

    public int getAppUid() {
        return this.mAppUid;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    @Nullable
    public BubbleBarExpandedView getBubbleBarExpandedView() {
        return this.mBubbleBarExpandedView;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public BubbleIcon getBubbleIcon() {
        return this.mBubbleIcon;
    }

    @Nullable
    public String getChannelId() {
        return this.mChannelId;
    }

    @Nullable
    public IBinder getClientToken() {
        return this.mClientToken;
    }

    @Nullable
    public BubbleTransitions.BubbleTransition getCurrentTransition() {
        return this.mCurrentTransition;
    }

    @Nullable
    public PendingIntent getDeleteIntent() {
        return this.mDeleteIntent;
    }

    public float getDesiredHeight(Context context) {
        return this.mDesiredHeightResId != 0 ? getDimenForPackageUser(context, r0, this.mPackageName, this.mUser.getIdentifier()) : this.mDesiredHeight * context.getResources().getDisplayMetrics().density;
    }

    public String getDesiredHeightString() {
        int i = this.mDesiredHeightResId;
        return i != 0 ? String.valueOf(i) : String.valueOf(this.mDesiredHeight);
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public int getDotColor() {
        return this.mDotColor;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    @Nullable
    public BubbleExpandedView getExpandedView() {
        return this.mExpandedView;
    }

    public int getFlags() {
        return this.mFlags;
    }

    public FlyoutMessage getFlyoutMessage() {
        return this.mFlyoutMessage;
    }

    public String getGroupKey() {
        return this.mGroupKey;
    }

    @Nullable
    public Icon getIcon() {
        return this.mIcon;
    }

    public InstanceId getInstanceId() {
        return this.mInstanceId;
    }

    @Nullable
    public Intent getIntent() {
        return this.mIntent;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public String getKey() {
        return this.mKey;
    }

    public long getLastActivity() {
        return Math.max(this.mLastUpdated, this.mLastAccessed);
    }

    public LocusId getLocusId() {
        return this.mLocusId;
    }

    public String getMetadataShortcutId() {
        return this.mMetadataShortcutId;
    }

    public int getNotificationId() {
        return this.mNotificationId;
    }

    public BubbleTaskView getOrCreateBubbleTaskView(BubbleTaskViewFactory bubbleTaskViewFactory) {
        if (this.mBubbleTaskView == null) {
            this.mBubbleTaskView = bubbleTaskViewFactory.create();
        }
        return this.mBubbleTaskView;
    }

    @NonNull
    public String getPackageName() {
        return this.mPackageName;
    }

    @Nullable
    public PendingIntent getPendingIntent() {
        return this.mPendingIntent;
    }

    public boolean getPendingIntentCanceled() {
        return this.mPendingIntentCanceled;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public BitmapInfo getRawAppBadge() {
        return this.mRawBadgeBitmap;
    }

    public int getRawDesiredHeight() {
        return this.mDesiredHeight;
    }

    public int getRawDesiredHeightResId() {
        return this.mDesiredHeightResId;
    }

    public Intent getSettingsIntent(Context context) {
        Intent intent = new Intent("android.settings.APP_NOTIFICATION_BUBBLE_SETTINGS");
        intent.putExtra("android.provider.extra.APP_PACKAGE", getPackageName());
        int uid = getUid(context);
        if (uid != -1) {
            intent.putExtra("app_uid", uid);
        }
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        return intent;
    }

    public String getShortcutId() {
        return getShortcutInfo() != null ? getShortcutInfo().getId() : getMetadataShortcutId();
    }

    @Nullable
    public ShortcutInfo getShortcutInfo() {
        return this.mShortcutInfo;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public int getTaskId() {
        BubbleBarExpandedView bubbleBarExpandedView = this.mBubbleBarExpandedView;
        if (bubbleBarExpandedView != null) {
            return bubbleBarExpandedView.getTaskId();
        }
        BubbleExpandedView bubbleExpandedView = this.mExpandedView;
        return bubbleExpandedView != null ? bubbleExpandedView.getTaskId() : this.mTaskId;
    }

    public TaskView getTaskView() {
        return this.mBubbleTaskView.getTaskView();
    }

    public UserHandle getUser() {
        return this.mUser;
    }

    public boolean hasMetadataShortcutId() {
        String str = this.mMetadataShortcutId;
        return (str == null || str.isEmpty()) ? false : true;
    }

    public int hashCode() {
        return Objects.hash(this.mKey);
    }

    public void inflate(BubbleViewInfoTask.Callback callback, Context context, BubbleExpandedViewManager bubbleExpandedViewManager, BubbleTaskViewFactory bubbleTaskViewFactory, @Nullable BubbleStackView bubbleStackView, @Nullable BubbleBarLayerView bubbleBarLayerView, BubbleIconFactory bubbleIconFactory, boolean z, BubbleViewInfoTask.Factory factory) {
        BubbleLog.v("Bubble.inflate() key=%s", getKey());
        BubbleViewInfoTask bubbleViewInfoTask = this.mInflationTask;
        if (bubbleViewInfoTask != null && !bubbleViewInfoTask.isFinished()) {
            this.mInflationTask.cancel();
        }
        BubbleViewInfoTask bubbleViewInfoTaskCreate = factory.create(this, context, bubbleExpandedViewManager, bubbleTaskViewFactory, bubbleStackView, bubbleBarLayerView, bubbleIconFactory, z, callback);
        this.mInflationTask = bubbleViewInfoTaskCreate;
        if (this.mInflateSynchronously) {
            bubbleViewInfoTaskCreate.startSync();
        } else {
            bubbleViewInfoTaskCreate.start();
        }
    }

    public boolean isApp() {
        return this.mType == BubbleType.TYPE_APP;
    }

    public boolean isBubble() {
        return this.mIsBubble;
    }

    public boolean isChat() {
        return this.mType == BubbleType.TYPE_CHAT;
    }

    public boolean isCleanupDeferred() {
        return this.mIsCleanupDeferred;
    }

    public boolean isConvertingToBar() {
        return getCurrentTransition() != null && getCurrentTransition().isConvertingBubbleToBar();
    }

    public boolean isConvertingToFloating() {
        return getCurrentTransition() != null && getCurrentTransition().isConvertingBubbleToFloating();
    }

    public boolean isDismissable() {
        return this.mIsDismissable;
    }

    public boolean isEnabled(int i) {
        return (this.mFlags & i) != 0;
    }

    public boolean isHasLauncherCategory() {
        return this.mHasLauncherCategory;
    }

    public boolean isImportantConversation() {
        return this.mIsImportantConversation;
    }

    public boolean isInflated() {
        return ((this.mIconView == null || this.mExpandedView == null) && this.mBubbleBarExpandedView == null) ? false : true;
    }

    public boolean isJumpcutBubbleSwitching() {
        return getCurrentTransition() != null && getCurrentTransition().isJumpcutBubbleSwitching();
    }

    public boolean isNote() {
        return this.mType == BubbleType.TYPE_NOTE;
    }

    public boolean isPendingIntentActive() {
        return this.mPendingIntentActive;
    }

    public boolean isPendingRemoval() {
        return this.mIsPendingRemoval;
    }

    public boolean isShortcut() {
        return this.mType == BubbleType.TYPE_SHORTCUT;
    }

    public boolean isSuppressable() {
        return (this.mFlags & 4) != 0;
    }

    public boolean isSuppressed() {
        return (this.mFlags & 8) != 0;
    }

    public boolean isTaskValidToBubbleOnSmallScreen() {
        return this.mIsTaskValidToBubbleOnSmallScreen;
    }

    public boolean isTextChanged() {
        return this.mIsTextChanged;
    }

    public void markAsAccessedAt(long j) {
        this.mLastAccessed = j;
        setSuppressNotification(true);
        setShowDot(false);
    }

    public void markAsPendingRemoval() {
        this.mIsPendingRemoval = true;
    }

    public void markUpdatedAt(long j) {
        this.mLastUpdated = j;
    }

    public void setCurrentTransition(@Nullable BubbleTransitions.BubbleTransition bubbleTransition) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 3093060422485422874L, 0L, String.valueOf(bubbleTransition));
        }
        this.mCurrentTransition = bubbleTransition;
    }

    public void setEntry(@NonNull BubbleEntry bubbleEntry) {
        PendingIntent pendingIntent;
        Objects.requireNonNull(bubbleEntry);
        boolean zShowDot = showDot();
        this.mLastUpdated = bubbleEntry.getStatusBarNotification().getPostTime();
        this.mIsBubble = bubbleEntry.getStatusBarNotification().getNotification().isBubbleNotification();
        this.mPackageName = bubbleEntry.getStatusBarNotification().getPackageName();
        this.mUser = bubbleEntry.getStatusBarNotification().getUser();
        this.mTitle = getTitle(bubbleEntry);
        this.mChannelId = bubbleEntry.getStatusBarNotification().getNotification().getChannelId();
        this.mNotificationId = bubbleEntry.getStatusBarNotification().getId();
        this.mAppUid = bubbleEntry.getStatusBarNotification().getUid();
        this.mInstanceId = bubbleEntry.getStatusBarNotification().getInstanceId();
        this.mFlyoutMessage = extractFlyoutMessage(bubbleEntry);
        if (bubbleEntry.getRanking() != null) {
            this.mShortcutInfo = bubbleEntry.getRanking().getConversationShortcutInfo();
            this.mIsTextChanged = bubbleEntry.getRanking().isTextChanged();
            if (bubbleEntry.getRanking().getChannel() != null) {
                this.mIsImportantConversation = bubbleEntry.getRanking().getChannel().isImportantConversation();
            }
        }
        if (bubbleEntry.getBubbleMetadata() != null) {
            this.mMetadataShortcutId = bubbleEntry.getBubbleMetadata().getShortcutId();
            this.mFlags = bubbleEntry.getBubbleMetadata().getFlags();
            this.mDesiredHeight = bubbleEntry.getBubbleMetadata().getDesiredHeight();
            this.mDesiredHeightResId = bubbleEntry.getBubbleMetadata().getDesiredHeightResId();
            this.mIcon = bubbleEntry.getBubbleMetadata().getIcon();
            if (!this.mPendingIntentActive || (pendingIntent = this.mPendingIntent) == null) {
                PendingIntent pendingIntent2 = this.mPendingIntent;
                if (pendingIntent2 != null) {
                    pendingIntent2.unregisterCancelListener(this.mPendingIntentCancelListener);
                }
                PendingIntent intent = bubbleEntry.getBubbleMetadata().getIntent();
                this.mPendingIntent = intent;
                if (intent != null) {
                    intent.registerCancelListener(this.mPendingIntentCancelListener);
                }
            } else if (pendingIntent != null && bubbleEntry.getBubbleMetadata().getIntent() == null) {
                this.mPendingIntent.unregisterCancelListener(this.mPendingIntentCancelListener);
                this.mPendingIntentActive = false;
                this.mPendingIntent = null;
            }
            this.mDeleteIntent = bubbleEntry.getBubbleMetadata().getDeleteIntent();
        }
        this.mIsDismissable = bubbleEntry.isDismissable();
        this.mShouldSuppressNotificationDot = bubbleEntry.shouldSuppressNotificationDot();
        this.mShouldSuppressNotificationList = bubbleEntry.shouldSuppressNotificationList();
        this.mShouldSuppressPeek = bubbleEntry.shouldSuppressPeek();
        if (zShowDot != showDot()) {
            setShowDot(showDot());
        }
    }

    public void setFlyoutMessage(FlyoutMessage flyoutMessage) {
        this.mFlyoutMessage = flyoutMessage;
    }

    public void setInflateSynchronously(boolean z) {
        this.mInflateSynchronously = z;
    }

    public void setIntent(Intent intent) {
        this.mIntent = intent;
    }

    public void setIsBubble(boolean z) {
        this.mIsBubble = z;
    }

    public void setIsCleanupDeferred(boolean z) {
        this.mIsCleanupDeferred = z;
    }

    public void setIsTaskValidToBubbleOnSmallScreen(boolean z) {
        this.mIsTaskValidToBubbleOnSmallScreen = z;
    }

    public void setPendingIntentActive() {
        this.mPendingIntentActive = true;
    }

    public void setPendingIntentCanceled() {
        this.mPendingIntentCanceled = true;
    }

    @VisibleForTesting
    public void setShouldAutoExpand(boolean z) {
        Bubbles.BubbleMetadataFlagListener bubbleMetadataFlagListener;
        boolean zShouldAutoExpand = shouldAutoExpand();
        if (z) {
            enable(1);
        } else {
            disable(1);
        }
        if (zShouldAutoExpand == z || (bubbleMetadataFlagListener = this.mBubbleMetadataFlagListener) == null) {
            return;
        }
        bubbleMetadataFlagListener.onBubbleMetadataFlagChanged(this);
    }

    public void setShowDot(boolean z) {
        this.mShowBubbleUpdateDot = z;
        BadgedImageView badgedImageView = this.mIconView;
        if (badgedImageView != null) {
            badgedImageView.updateDotVisibility(true);
        }
    }

    public void setSuppressBubble(boolean z) {
        Bubbles.BubbleMetadataFlagListener bubbleMetadataFlagListener;
        if (!isSuppressable()) {
            Log.e(TAG, "calling setSuppressBubble on " + getKey() + " when bubble not suppressable");
            return;
        }
        boolean zIsSuppressed = isSuppressed();
        int i = this.mFlags;
        if (z) {
            this.mFlags = i | 8;
        } else {
            this.mFlags = i & (-9);
        }
        if (zIsSuppressed == z || (bubbleMetadataFlagListener = this.mBubbleMetadataFlagListener) == null) {
            return;
        }
        bubbleMetadataFlagListener.onBubbleMetadataFlagChanged(this);
    }

    public void setSuppressFlyout(boolean z) {
        this.mSuppressFlyout = z;
    }

    @VisibleForTesting
    public void setSuppressNotification(boolean z) {
        Bubbles.BubbleMetadataFlagListener bubbleMetadataFlagListener;
        boolean zShowInShade = showInShade();
        int i = this.mFlags;
        if (z) {
            this.mFlags = i | 2;
        } else {
            this.mFlags = i & (-3);
        }
        if (showInShade() == zShowInShade || (bubbleMetadataFlagListener = this.mBubbleMetadataFlagListener) == null) {
            return;
        }
        bubbleMetadataFlagListener.onBubbleMetadataFlagChanged(this);
    }

    public void setTaskShouldBeRemoved(boolean z) {
        BubbleTaskView bubbleTaskView = this.mBubbleTaskView;
        if (bubbleTaskView != null) {
            bubbleTaskView.setTaskShouldBeRemoved(z);
        }
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public void setTaskViewVisibility(boolean z) {
        BubbleExpandedView bubbleExpandedView = this.mExpandedView;
        if (bubbleExpandedView != null) {
            bubbleExpandedView.setContentVisibility(z);
        }
    }

    @VisibleForTesting
    public void setTextChangedForTest(boolean z) {
        this.mIsTextChanged = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setViewInfo(BubbleViewInfoTask.BubbleViewInfo bubbleViewInfo) {
        setIsCleanupDeferred(false);
        if (!isInflated()) {
            this.mIconView = bubbleViewInfo.imageView;
            BubbleExpandedView bubbleExpandedView = bubbleViewInfo.expandedView;
            this.mExpandedView = bubbleExpandedView;
            BubbleBarExpandedView bubbleBarExpandedView = bubbleViewInfo.bubbleBarExpandedView;
            this.mBubbleBarExpandedView = bubbleBarExpandedView;
            String str = this.mKey;
            if (bubbleExpandedView == null) {
                bubbleExpandedView = bubbleBarExpandedView;
            }
            BubbleLog.d("Bubble.setViewInfo() key=%s setting expanded view info to %s", str, bubbleExpandedView);
        }
        this.mShortcutInfo = bubbleViewInfo.shortcutInfo;
        String str2 = bubbleViewInfo.appName;
        this.mAppName = str2;
        if (this.mTitle == null) {
            this.mTitle = str2;
        }
        this.mFlyoutMessage = bubbleViewInfo.flyoutMessage;
        this.mBadgeBitmap = bubbleViewInfo.badgeBitmap;
        this.mRawBadgeBitmap = bubbleViewInfo.rawBadgeBitmap;
        this.mBubbleIcon = bubbleViewInfo.bubbleIcon;
        this.mDotColor = bubbleViewInfo.dotColor;
        this.mUserType = bubbleViewInfo.userType;
        BubbleExpandedView bubbleExpandedView2 = this.mExpandedView;
        if (bubbleExpandedView2 != null) {
            bubbleExpandedView2.update(this);
        }
        BubbleBarExpandedView bubbleBarExpandedView2 = this.mBubbleBarExpandedView;
        if (bubbleBarExpandedView2 != null) {
            bubbleBarExpandedView2.update(this);
        }
        BadgedImageView badgedImageView = this.mIconView;
        if (badgedImageView != null) {
            badgedImageView.setRenderedBubble(this);
        }
    }

    public boolean shouldAutoExpand() {
        return isEnabled(1);
    }

    public boolean showAppBadge() {
        return !isApp();
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public boolean showDot() {
        return (!this.mShowBubbleUpdateDot || this.mShouldSuppressNotificationDot || shouldSuppressNotification()) ? false : true;
    }

    @VisibleForTesting
    public boolean showFlyout() {
        return (this.mSuppressFlyout || this.mShouldSuppressPeek || shouldSuppressNotification() || this.mShouldSuppressNotificationList) ? false : true;
    }

    public boolean showInShade() {
        return (shouldSuppressNotification() && this.mIsDismissable) ? false : true;
    }

    public void stopInflation() {
        BubbleViewInfoTask bubbleViewInfoTask = this.mInflationTask;
        if (bubbleViewInfoTask == null) {
            return;
        }
        bubbleViewInfoTask.cancel();
    }

    public String toString() {
        return OpaqueKey$$ExternalSyntheticOutline0.m(new StringBuilder("Bubble{"), this.mKey, '}');
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    @Nullable
    public BadgedImageView getIconView() {
        return this.mIconView;
    }

    public static Bubble createAppBubble(PendingIntent pendingIntent, UserHandle userHandle) {
        return new Bubble(pendingIntent, userHandle, getAppBubbleKeyForApp(ComponentUtils.getPackageName(pendingIntent), userHandle));
    }

    public static Bubble createClientControlledAppBubble(PendingIntent pendingIntent, UserHandle userHandle, @Nullable Icon icon, IBinder iBinder) {
        Bubble bubble = new Bubble(pendingIntent, userHandle, getAppBubbleKeyForApp(ComponentUtils.getPackageName(pendingIntent), userHandle));
        bubble.mIcon = icon;
        bubble.mClientToken = iBinder;
        return bubble;
    }

    public void cleanupViews() {
        cleanupViews(true);
    }

    @Nullable
    public String getTitle() {
        return this.mTitle;
    }

    public void cleanupExpandedView() {
        cleanupExpandedView(true);
    }

    @VisibleForTesting(visibility = VisibleForTesting.Visibility.PRIVATE)
    public Bubble(@NonNull BubbleEntry bubbleEntry, Bubbles.BubbleMetadataFlagListener bubbleMetadataFlagListener, Bubbles.PendingIntentCanceledListener pendingIntentCanceledListener, @ShellMainThread Executor executor) {
        this.mShowBubbleUpdateDot = true;
        this.mIsTaskValidToBubbleOnSmallScreen = true;
        this.mAppUid = -1;
        this.mIsCleanupDeferred = false;
        this.mType = BubbleType.TYPE_CHAT;
        this.mHasLauncherCategory = false;
        this.mKey = bubbleEntry.getKey();
        this.mGroupKey = bubbleEntry.getGroupKey();
        this.mLocusId = bubbleEntry.getLocusId();
        this.mBubbleMetadataFlagListener = bubbleMetadataFlagListener;
        Bubble$$ExternalSyntheticLambda0 bubble$$ExternalSyntheticLambda0 = new Bubble$$ExternalSyntheticLambda0();
        bubble$$ExternalSyntheticLambda0.f$0 = this;
        bubble$$ExternalSyntheticLambda0.f$1 = executor;
        bubble$$ExternalSyntheticLambda0.f$2 = pendingIntentCanceledListener;
        VarHandle.storeStoreFence();
        this.mPendingIntentCancelListener = bubble$$ExternalSyntheticLambda0;
        this.mTaskId = -1;
        setEntry(bubbleEntry);
    }

    private Bubble(Intent intent, UserHandle userHandle, @Nullable Icon icon, BubbleType bubbleType, String str) {
        this.mShowBubbleUpdateDot = true;
        this.mIsTaskValidToBubbleOnSmallScreen = true;
        this.mAppUid = -1;
        this.mIsCleanupDeferred = false;
        this.mGroupKey = null;
        this.mLocusId = null;
        this.mFlags = 0;
        this.mUser = userHandle;
        this.mIcon = icon;
        this.mType = bubbleType;
        this.mHasLauncherCategory = bubbleType == BubbleType.TYPE_APP && intent.hasCategory("android.intent.category.LAUNCHER");
        this.mKey = str;
        this.mShowBubbleUpdateDot = false;
        this.mTaskId = -1;
        this.mIntent = intent;
        this.mDesiredHeight = Integer.MAX_VALUE;
        this.mPackageName = intent.getPackage();
    }

    private Bubble(PendingIntent pendingIntent, UserHandle userHandle, String str) {
        this.mShowBubbleUpdateDot = true;
        this.mIsTaskValidToBubbleOnSmallScreen = true;
        this.mAppUid = -1;
        this.mIsCleanupDeferred = false;
        this.mGroupKey = null;
        this.mLocusId = null;
        this.mFlags = 0;
        this.mUser = userHandle;
        this.mIcon = null;
        this.mType = BubbleType.TYPE_APP;
        this.mHasLauncherCategory = pendingIntent.getIntent() != null && pendingIntent.getIntent().hasCategory("android.intent.category.LAUNCHER");
        this.mKey = str;
        this.mShowBubbleUpdateDot = false;
        this.mTaskId = -1;
        this.mPendingIntent = pendingIntent;
        this.mIntent = null;
        this.mDesiredHeight = Integer.MAX_VALUE;
        this.mPackageName = ComponentUtils.getPackageName(pendingIntent);
    }

    private Bubble(ShortcutInfo shortcutInfo) {
        this.mShowBubbleUpdateDot = true;
        this.mIsTaskValidToBubbleOnSmallScreen = true;
        this.mAppUid = -1;
        this.mIsCleanupDeferred = false;
        this.mGroupKey = null;
        this.mLocusId = null;
        this.mFlags = 0;
        this.mUser = shortcutInfo.getUserHandle();
        this.mIcon = shortcutInfo.getIcon();
        this.mType = BubbleType.TYPE_SHORTCUT;
        this.mHasLauncherCategory = false;
        this.mKey = getBubbleKeyForShortcut(shortcutInfo);
        this.mShowBubbleUpdateDot = false;
        this.mTaskId = -1;
        this.mIntent = null;
        this.mDesiredHeight = Integer.MAX_VALUE;
        this.mPackageName = shortcutInfo.getPackage();
        this.mShortcutInfo = shortcutInfo;
    }

    private Bubble(TaskInfo taskInfo, UserHandle userHandle, @Nullable Icon icon, String str) {
        this.mShowBubbleUpdateDot = true;
        this.mIsTaskValidToBubbleOnSmallScreen = true;
        this.mAppUid = -1;
        this.mIsCleanupDeferred = false;
        this.mGroupKey = null;
        this.mLocusId = null;
        this.mFlags = 0;
        this.mUser = userHandle;
        this.mIcon = icon;
        this.mType = BubbleType.TYPE_APP;
        this.mKey = str;
        this.mShowBubbleUpdateDot = false;
        this.mTaskId = taskInfo.taskId;
        Intent intent = taskInfo.baseIntent;
        this.mIntent = intent;
        this.mHasLauncherCategory = intent != null && intent.hasCategory("android.intent.category.LAUNCHER");
        this.mDesiredHeight = Integer.MAX_VALUE;
        this.mPackageName = taskInfo.baseActivity.getPackageName();
    }
}
