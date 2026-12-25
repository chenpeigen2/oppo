package com.android.systemui.statusbar.policy;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Intent;
import android.content.pm.ShortcutManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.Log;
import android.view.View;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.DependencyEx;
import com.android.systemui.OplusUtilsEx;
import com.android.systemui.R;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.policy.RemoteInputView;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class RemoteInputViewControllerImpl implements RemoteInputViewController {
    private NotificationRemoteInputManager.BouncerChecker bouncerChecker;
    private final NotificationEntry entry;
    public boolean isBound;
    private final FeatureFlags mFlags;
    private final View.OnFocusChangeListener onFocusChangeListener;
    private final Runnable onSendRemoteInputListener;
    private PendingIntent pendingIntent;
    private RemoteInput remoteInput;
    private final RemoteInputController remoteInputController;
    private final RemoteInputQuickSettingsDisabler remoteInputQuickSettingsDisabler;
    private RemoteInput[] remoteInputs;
    private final ShortcutManager shortcutManager;
    private final UiEventLogger uiEventLogger;
    private final RemoteInputView view;
    private final ArraySet<OnSendRemoteInputListener> onSendListeners = new ArraySet<>();
    private final Lazy mainScope$delegate = LazyKt__LazyJVMKt.lazy(new RemoteInputViewControllerImpl$$ExternalSyntheticLambda0());

    public RemoteInputViewControllerImpl(RemoteInputView remoteInputView, NotificationEntry notificationEntry, RemoteInputQuickSettingsDisabler remoteInputQuickSettingsDisabler, RemoteInputController remoteInputController, ShortcutManager shortcutManager, UiEventLogger uiEventLogger, FeatureFlags featureFlags) {
        this.view = remoteInputView;
        this.entry = notificationEntry;
        this.remoteInputQuickSettingsDisabler = remoteInputQuickSettingsDisabler;
        this.remoteInputController = remoteInputController;
        this.shortcutManager = shortcutManager;
        this.uiEventLogger = uiEventLogger;
        this.mFlags = featureFlags;
        RemoteInputViewControllerImpl$onFocusChangeListener$1 remoteInputViewControllerImpl$onFocusChangeListener$1 = new RemoteInputViewControllerImpl$onFocusChangeListener$1();
        remoteInputViewControllerImpl$onFocusChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onFocusChangeListener = remoteInputViewControllerImpl$onFocusChangeListener$1;
        RemoteInputViewControllerImpl$onSendRemoteInputListener$1 remoteInputViewControllerImpl$onSendRemoteInputListener$1 = new RemoteInputViewControllerImpl$onSendRemoteInputListener$1();
        remoteInputViewControllerImpl$onSendRemoteInputListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onSendRemoteInputListener = remoteInputViewControllerImpl$onSendRemoteInputListener$1;
    }

    public static final Intent access$prepareRemoteInput(RemoteInputViewControllerImpl remoteInputViewControllerImpl, RemoteInput remoteInput) throws Resources.NotFoundException {
        NotificationEntry notificationEntry = remoteInputViewControllerImpl.entry;
        if (notificationEntry.remoteInputAttachment == null) {
            Bundle bundle = new Bundle();
            bundle.putString(remoteInput.getResultKey(), remoteInputViewControllerImpl.view.getText().toString());
            Intent intentAddFlags = new Intent().addFlags(268435456);
            RemoteInput.addResultsToIntent(remoteInputViewControllerImpl.getRemoteInputs(), intentAddFlags, bundle);
            remoteInputViewControllerImpl.entry.remoteInputText = remoteInputViewControllerImpl.view.getText();
            remoteInputViewControllerImpl.view.setAttachment(null);
            NotificationEntry notificationEntry2 = remoteInputViewControllerImpl.entry;
            notificationEntry2.remoteInputUri = null;
            notificationEntry2.remoteInputMimeType = null;
            RemoteInput.setResultsSource(intentAddFlags, remoteInputViewControllerImpl.getRemoteInputResultsSource());
            return intentAddFlags;
        }
        String str = notificationEntry.remoteInputMimeType;
        Uri uri = notificationEntry.remoteInputUri;
        HashMap map = new HashMap();
        map.put(str, uri);
        RemoteInputController remoteInputController = remoteInputViewControllerImpl.remoteInputController;
        StatusBarNotification sbn = remoteInputViewControllerImpl.entry.getSbn();
        RemoteInputUriController remoteInputUriController = remoteInputController.mRemoteInputUriController;
        remoteInputUriController.getClass();
        try {
            remoteInputUriController.mStatusBarManagerService.grantInlineReplyUriPermission(sbn.getKey(), uri, sbn.getUser(), sbn.getPackageName());
        } catch (Exception e) {
            Log.e("RemoteInputUriController", "Failed to grant URI permissions:" + e.getMessage(), e);
        }
        Intent intentAddFlags2 = new Intent().addFlags(268435456);
        RemoteInput.addDataResultToIntent(remoteInput, intentAddFlags2, map);
        Bundle bundle2 = new Bundle();
        bundle2.putString(remoteInput.getResultKey(), remoteInputViewControllerImpl.view.getText().toString());
        RemoteInput.addResultsToIntent(remoteInputViewControllerImpl.getRemoteInputs(), intentAddFlags2, bundle2);
        CharSequence label = remoteInputViewControllerImpl.entry.remoteInputAttachment.getClip().getDescription().getLabel();
        if (TextUtils.isEmpty(label)) {
            label = remoteInputViewControllerImpl.getResources().getString(R.string.remote_input_image_insertion_text);
        }
        if (!TextUtils.isEmpty(remoteInputViewControllerImpl.view.getText())) {
            label = "\"" + ((Object) label) + "\" " + ((Object) remoteInputViewControllerImpl.view.getText());
        }
        remoteInputViewControllerImpl.entry.remoteInputText = label;
        RemoteInput.setResultsSource(intentAddFlags2, remoteInputViewControllerImpl.getRemoteInputResultsSource());
        return intentAddFlags2;
    }

    public static final void access$sendRemoteInput(RemoteInputViewControllerImpl remoteInputViewControllerImpl, PendingIntent pendingIntent, Intent intent) {
        NotificationRemoteInputManager.BouncerChecker bouncerChecker = remoteInputViewControllerImpl.getBouncerChecker();
        if (bouncerChecker != null) {
            bouncerChecker.showBouncerIfNecessary();
            throw null;
        }
        RemoteInputView remoteInputView = remoteInputViewControllerImpl.view;
        remoteInputView.mEditText.setEnabled(false);
        remoteInputView.mSending = true;
        remoteInputView.mSendButton.setVisibility(4);
        remoteInputView.mProgressBar.setVisibility(0);
        remoteInputView.mEditText.mShowImeOnInputConnection = false;
        NotificationEntry notificationEntry = remoteInputViewControllerImpl.entry;
        SystemClock.elapsedRealtime();
        notificationEntry.getClass();
        NotificationEntry notificationEntry2 = remoteInputViewControllerImpl.entry;
        notificationEntry2.mRemoteEditImeAnimatingAway = true;
        RemoteInputController remoteInputController = remoteInputViewControllerImpl.remoteInputController;
        String key = notificationEntry2.getKey();
        Object obj = remoteInputViewControllerImpl.view.mToken;
        remoteInputController.getClass();
        Objects.requireNonNull(key);
        Objects.requireNonNull(obj);
        remoteInputController.mSpinning.put(key, obj);
        remoteInputViewControllerImpl.remoteInputController.removeRemoteInput(remoteInputViewControllerImpl.entry, remoteInputViewControllerImpl.view.mToken, "RemoteInputViewController#sendRemoteInput");
        RemoteInputController remoteInputController2 = remoteInputViewControllerImpl.remoteInputController;
        NotificationEntry notificationEntry3 = remoteInputViewControllerImpl.entry;
        int size = remoteInputController2.mCallbacks.size();
        for (int i = 0; i < size; i++) {
            ((RemoteInputController.Callback) remoteInputController2.mCallbacks.get(i)).onRemoteInputSent(notificationEntry3);
        }
        remoteInputViewControllerImpl.entry.hasSentReply = true;
        Iterator it = CollectionsKt___CollectionsKt.toList(remoteInputViewControllerImpl.onSendListeners).iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        RemoteInputViewControllerImpl$sendRemoteInput$sendTask$1 remoteInputViewControllerImpl$sendRemoteInput$sendTask$1 = new RemoteInputViewControllerImpl$sendRemoteInput$sendTask$1();
        remoteInputViewControllerImpl$sendRemoteInput$sendTask$1.this$0 = remoteInputViewControllerImpl;
        remoteInputViewControllerImpl$sendRemoteInput$sendTask$1.$pendingIntent = pendingIntent;
        remoteInputViewControllerImpl$sendRemoteInput$sendTask$1.$intent = intent;
        VarHandle.storeStoreFence();
        if (((OplusUtilsEx) DependencyEx.sDependency.getDependency(OplusUtilsEx.class)).isOplusLogic()) {
            BuildersKt.launch$default(remoteInputViewControllerImpl.getMainScope(), Dispatchers.getDefault(), null, new RemoteInputViewControllerImpl$sendRemoteInput$1(remoteInputViewControllerImpl$sendRemoteInput$sendTask$1, null), 2);
        } else {
            remoteInputViewControllerImpl$sendRemoteInput$sendTask$1.run();
        }
        remoteInputViewControllerImpl.view.setAttachment(null);
    }

    private final CoroutineScope getMainScope() {
        return (CoroutineScope) this.mainScope$delegate.getValue();
    }

    private final int getRemoteInputResultsSource() {
        return this.entry.editedSuggestionInfo != null ? 1 : 0;
    }

    private final Resources getResources() {
        return this.view.getResources();
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewController
    public void addOnSendRemoteInputListener(OnSendRemoteInputListener onSendRemoteInputListener) {
        this.onSendListeners.add(onSendRemoteInputListener);
    }

    public final void bind() {
        if (this.isBound) {
            return;
        }
        this.isBound = true;
        RemoteInput remoteInput = getRemoteInput();
        if (remoteInput != null) {
            this.view.setHintText(remoteInput.getLabel());
            this.view.setSupportedMimeTypes(remoteInput.getAllowedDataTypes());
        }
        RemoteInputView remoteInputView = this.view;
        remoteInputView.mEditTextFocusChangeListeners.add(this.onFocusChangeListener);
        RemoteInputView remoteInputView2 = this.view;
        remoteInputView2.mOnSendListeners.add(this.onSendRemoteInputListener);
    }

    public final void close() {
        RemoteInputView.RemoteEditText remoteEditText = this.view.mEditText;
        int i = RemoteInputView.RemoteEditText.$r8$clinit;
        remoteEditText.defocusIfNeeded(false);
    }

    public final void focus() {
        this.view.focus();
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewController
    public NotificationRemoteInputManager.BouncerChecker getBouncerChecker() {
        return this.bouncerChecker;
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewController
    public PendingIntent getPendingIntent() {
        return this.pendingIntent;
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewController
    public RemoteInput getRemoteInput() {
        return this.remoteInput;
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewController
    public RemoteInput[] getRemoteInputs() {
        return this.remoteInputs;
    }

    public final boolean isActive() {
        return this.view.isActive();
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewController
    public void removeOnSendRemoteInputListener(OnSendRemoteInputListener onSendRemoteInputListener) {
        this.onSendListeners.remove(onSendRemoteInputListener);
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewController
    public void setBouncerChecker(NotificationRemoteInputManager.BouncerChecker bouncerChecker) {
        this.bouncerChecker = bouncerChecker;
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewController
    public void setEditedSuggestionInfo(NotificationEntry.EditedSuggestionInfo editedSuggestionInfo) {
        NotificationEntry notificationEntry = this.entry;
        notificationEntry.editedSuggestionInfo = editedSuggestionInfo;
        if (editedSuggestionInfo != null) {
            notificationEntry.remoteInputText = editedSuggestionInfo.originalText;
            notificationEntry.remoteInputAttachment = null;
        }
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewController
    public void setPendingIntent(PendingIntent pendingIntent) {
        this.pendingIntent = pendingIntent;
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewController
    public void setRemoteInput(RemoteInput remoteInput) {
        this.remoteInput = remoteInput;
        if (remoteInput != null) {
            if (!this.isBound) {
                remoteInput = null;
            }
            if (remoteInput != null) {
                this.view.setHintText(remoteInput.getLabel());
                this.view.setSupportedMimeTypes(remoteInput.getAllowedDataTypes());
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewController
    public void setRemoteInputs(RemoteInput[] remoteInputArr) {
        this.remoteInputs = remoteInputArr;
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewController
    public /* bridge */ /* synthetic */ void stealFocusFrom(RemoteInputViewController remoteInputViewController) {
        super.stealFocusFrom(remoteInputViewController);
    }

    public final void unbind() {
        if (this.isBound) {
            this.isBound = false;
            RemoteInputView remoteInputView = this.view;
            remoteInputView.mEditTextFocusChangeListeners.remove(this.onFocusChangeListener);
            RemoteInputView remoteInputView2 = this.view;
            remoteInputView2.mOnSendListeners.remove(this.onSendRemoteInputListener);
        }
    }

    @Override // com.android.systemui.statusbar.policy.RemoteInputViewController
    public boolean updatePendingIntentFromActions(Notification.Action[] actionArr) {
        PendingIntent pendingIntent;
        Intent intent;
        RemoteInput[] remoteInputs;
        RemoteInput remoteInput;
        if (actionArr != null && (pendingIntent = getPendingIntent()) != null && (intent = pendingIntent.getIntent()) != null) {
            Iterator it = ArrayIteratorKt.iterator(actionArr);
            while (it.hasNext()) {
                Notification.Action action = (Notification.Action) it.next();
                PendingIntent pendingIntent2 = action.actionIntent;
                if (pendingIntent2 != null && (remoteInputs = action.getRemoteInputs()) != null && intent.filterEquals(pendingIntent2.getIntent())) {
                    int length = remoteInputs.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            remoteInput = null;
                            break;
                        }
                        remoteInput = remoteInputs[i];
                        if (remoteInput.getAllowFreeFormInput()) {
                            break;
                        }
                        i++;
                    }
                    if (remoteInput != null) {
                        setPendingIntent(pendingIntent2);
                        setRemoteInput(remoteInput);
                        setRemoteInputs(remoteInputs);
                        setEditedSuggestionInfo(null);
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
