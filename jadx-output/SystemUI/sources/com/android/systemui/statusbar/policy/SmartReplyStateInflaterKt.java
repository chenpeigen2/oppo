package com.android.systemui.statusbar.policy;

import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.recordissue.IssueRecordingState;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.FutureTask;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class SmartReplyStateInflaterKt {
    public static final /* synthetic */ int $r8$clinit = 0;
    private static final String TAG = "SmartReplyViewInflater";
    private static final ThreadPoolExecutor iconTaskThreadPool = new ThreadPoolExecutor(0, 25, 1, TimeUnit.MINUTES, new SynchronousQueue());

    public static final boolean areSuggestionsSimilar(InflatedSmartReplyState inflatedSmartReplyState, InflatedSmartReplyState inflatedSmartReplyState2) {
        if (inflatedSmartReplyState == inflatedSmartReplyState2) {
            return true;
        }
        if (inflatedSmartReplyState == null || inflatedSmartReplyState2 == null || inflatedSmartReplyState.getHasPhishingAction() != inflatedSmartReplyState2.getHasPhishingAction() || !Intrinsics.areEqual(inflatedSmartReplyState.getSmartRepliesList(), inflatedSmartReplyState2.getSmartRepliesList()) || !Intrinsics.areEqual(inflatedSmartReplyState.getSuppressedActionIndices(), inflatedSmartReplyState2.getSuppressedActionIndices())) {
            return false;
        }
        List<Notification.Action> smartActionsList = inflatedSmartReplyState.getSmartActionsList();
        List<Notification.Action> smartActionsList2 = inflatedSmartReplyState2.getSmartActionsList();
        if (smartActionsList != smartActionsList2) {
            if (smartActionsList != null && smartActionsList2 != null && smartActionsList.size() == smartActionsList2.size()) {
                for (int i = 0; i < smartActionsList.size(); i++) {
                    Notification.Action action = smartActionsList.get(i);
                    Notification.Action action2 = smartActionsList2.get(i);
                    if (TextUtils.equals(action.title, action2.title)) {
                        Icon icon = action.getIcon();
                        Icon icon2 = action2.getIcon();
                        if (!(icon == icon2 ? false : (icon == null || icon2 == null) ? true : !icon.sameAs(icon2)) && Objects.equals(action.actionIntent, action2.actionIntent)) {
                            RemoteInput[] remoteInputs = action.getRemoteInputs();
                            RemoteInput[] remoteInputs2 = action2.getRemoteInputs();
                            if (remoteInputs != remoteInputs2) {
                                if (remoteInputs != null && remoteInputs2 != null && remoteInputs.length == remoteInputs2.length) {
                                    for (int i2 = 0; i2 < remoteInputs.length; i2++) {
                                        RemoteInput remoteInput = remoteInputs[i2];
                                        RemoteInput remoteInput2 = remoteInputs2[i2];
                                        if (TextUtils.equals(remoteInput.getLabel(), remoteInput2.getLabel())) {
                                            CharSequence[] choices = remoteInput.getChoices();
                                            CharSequence[] choices2 = remoteInput2.getChoices();
                                            if (choices != choices2) {
                                                if (choices != null && choices2 != null && choices.length == choices2.length) {
                                                    for (int i3 = 0; i3 < choices.length; i3++) {
                                                        if (TextUtils.equals(choices[i3], choices2[i3])) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static final Drawable loadIconDrawableWithTimeout(Icon icon, Context context, int i) {
        Object objM10817constructorimpl;
        if (icon.getType() != 4 && icon.getType() != 6) {
            return icon.loadDrawable(context);
        }
        SmartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1 smartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1 = new SmartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1();
        smartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1.$icon = icon;
        smartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1.$packageContext = context;
        smartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1.$targetSize = i;
        VarHandle.storeStoreFence();
        FutureTask futureTask = new FutureTask(smartReplyStateInflaterKt$loadIconDrawableWithTimeout$bitmapTask$1);
        try {
            iconTaskThreadPool.execute(futureTask);
            objM10817constructorimpl = Result.m10817constructorimpl((Bitmap) futureTask.get(500L, TimeUnit.MILLISECONDS));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Log.e(TAG, "Failed to load " + icon + IssueRecordingState.TAG_TITLE_DELIMITER + thM10818exceptionOrNullimpl);
            futureTask.cancel(true);
            return null;
        }
        Drawable bitmapDrawable = new BitmapDrawable(context.getResources(), (Bitmap) objM10817constructorimpl);
        if (icon.getType() == 6) {
            bitmapDrawable = new AdaptiveIconDrawable(null, bitmapDrawable);
        }
        if (icon.hasTint()) {
            bitmapDrawable.mutate();
            bitmapDrawable.setTintList(icon.getTintList());
            bitmapDrawable.setTintBlendMode(icon.getTintBlendMode());
        }
        return bitmapDrawable;
    }

    public static final boolean shouldShowSmartReplyView(StatusBarNotification statusBarNotification, InflatedSmartReplyState inflatedSmartReplyState) {
        if (statusBarNotification == null) {
            return false;
        }
        if ((inflatedSmartReplyState.getSmartReplies() == null && inflatedSmartReplyState.getSmartActions() == null) || statusBarNotification.getNotification().extras.getBoolean("android.remoteInputSpinner", false)) {
            return false;
        }
        return !statusBarNotification.getNotification().extras.getBoolean("android.hideSmartReplies", false);
    }
}
