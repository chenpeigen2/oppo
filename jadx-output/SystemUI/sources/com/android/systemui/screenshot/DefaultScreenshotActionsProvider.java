package com.android.systemui.screenshot;

import android.app.assist.AssistContent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import androidx.appcompat.content.res.AppCompatResources;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.R;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordFeaturesInteractor;
import com.android.systemui.screenshot.ScreenshotActionsController;
import com.android.systemui.screenshot.ScreenshotActionsProvider;
import com.android.systemui.screenshot.ui.viewmodel.ActionButtonAppearance;
import com.android.systemui.screenshot.ui.viewmodel.PreviewAction;
import java.lang.invoke.VarHandle;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DefaultScreenshotActionsProvider implements ScreenshotActionsProvider {
    public static final Companion Companion = new Companion();
    private static final String TAG = "ScreenshotActionsPrvdr";
    private final ActionExecutor actionExecutor;
    private final ActionIntentCreator actionIntentCreator;
    private final ScreenshotActionsController.ActionsCallback actionsCallback;
    public boolean addedScrollChip;
    private final CoroutineScope applicationScope;
    private final Context context;
    private Function1 onScrollClick;
    private final PackageManager packageManager;
    private Function2 pendingAction;
    private final ScreenshotData request;
    private final UUID requestId;
    private ScreenshotSavedResult result;
    private final UiEventLogger uiEventLogger;
    private Uri webUri;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory extends ScreenshotActionsProvider.Factory {
        @Override // com.android.systemui.screenshot.ScreenshotActionsProvider.Factory
        DefaultScreenshotActionsProvider create(UUID uuid, ScreenshotData screenshotData, ActionExecutor actionExecutor, ScreenshotActionsController.ActionsCallback actionsCallback);

        @Override // com.android.systemui.screenshot.ScreenshotActionsProvider.Factory
        /* synthetic */ ScreenshotActionsProvider create(UUID uuid, ScreenshotData screenshotData, ActionExecutor actionExecutor, ScreenshotActionsController.ActionsCallback actionsCallback);
    }

    /* renamed from: $r8$lambda$-rx4zbmA9WKxAuVUGlhkR--9Wgk, reason: not valid java name */
    public static Unit m6633$r8$lambda$rx4zbmA9WKxAuVUGlhkR9Wgk(DefaultScreenshotActionsProvider defaultScreenshotActionsProvider) {
        Reflection.getOrCreateKotlinClass(DefaultScreenshotActionsProvider.class).getSimpleName();
        defaultScreenshotActionsProvider.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_EDIT_TAPPED, 0, defaultScreenshotActionsProvider.request.getPackageNameString());
        defaultScreenshotActionsProvider.onDeferrableActionTapped(new DefaultScreenshotActionsProvider$4$2(defaultScreenshotActionsProvider, null));
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$Llj0_oK7rl2toPmFqNEHecGG07g(DefaultScreenshotActionsProvider defaultScreenshotActionsProvider) {
        Reflection.getOrCreateKotlinClass(DefaultScreenshotActionsProvider.class).getSimpleName();
        defaultScreenshotActionsProvider.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_OPEN_TAPPED, 0, defaultScreenshotActionsProvider.request.getPackageNameString());
        defaultScreenshotActionsProvider.onDeferrableActionTapped(new DefaultScreenshotActionsProvider$5$2(defaultScreenshotActionsProvider, null));
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$SBpPgE4-hSrPEsfwZ9m40LmAcmc, reason: not valid java name */
    public static Unit m6634$r8$lambda$SBpPgE4hSrPEsfwZ9m40LmAcmc(DefaultScreenshotActionsProvider defaultScreenshotActionsProvider) {
        Reflection.getOrCreateKotlinClass(DefaultScreenshotActionsProvider.class).getSimpleName();
        defaultScreenshotActionsProvider.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_SHARE_TAPPED, 0, defaultScreenshotActionsProvider.request.getPackageNameString());
        defaultScreenshotActionsProvider.onDeferrableActionTapped(new DefaultScreenshotActionsProvider$2$2(defaultScreenshotActionsProvider, null));
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$Vls9pviTZKXzhH95T4SibC5VakQ(DefaultScreenshotActionsProvider defaultScreenshotActionsProvider) {
        Reflection.getOrCreateKotlinClass(DefaultScreenshotActionsProvider.class).getSimpleName();
        defaultScreenshotActionsProvider.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_PREVIEW_TAPPED, 0, defaultScreenshotActionsProvider.request.getPackageNameString());
        defaultScreenshotActionsProvider.onDeferrableActionTapped(new DefaultScreenshotActionsProvider$1$2(defaultScreenshotActionsProvider, null));
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$jF_h0r36a4xcbGRE3216Y7TGeTU(DefaultScreenshotActionsProvider defaultScreenshotActionsProvider) {
        Reflection.getOrCreateKotlinClass(DefaultScreenshotActionsProvider.class).getSimpleName();
        defaultScreenshotActionsProvider.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_COPY_TAPPED, 0, defaultScreenshotActionsProvider.request.getPackageNameString());
        defaultScreenshotActionsProvider.onDeferrableActionTapped(new DefaultScreenshotActionsProvider$3$2(defaultScreenshotActionsProvider, null));
        return Unit.INSTANCE;
    }

    public DefaultScreenshotActionsProvider(Context context, UiEventLogger uiEventLogger, ActionIntentCreator actionIntentCreator, PackageManager packageManager, CoroutineScope coroutineScope, ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor, UUID uuid, ScreenshotData screenshotData, ActionExecutor actionExecutor, ScreenshotActionsController.ActionsCallback actionsCallback) throws Resources.NotFoundException {
        this.context = context;
        this.uiEventLogger = uiEventLogger;
        this.actionIntentCreator = actionIntentCreator;
        this.packageManager = packageManager;
        this.applicationScope = coroutineScope;
        this.requestId = uuid;
        this.request = screenshotData;
        this.actionExecutor = actionExecutor;
        this.actionsCallback = actionsCallback;
        String string = context.getResources().getString(R.string.screenshot_edit_description);
        DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0 defaultScreenshotActionsProvider$$ExternalSyntheticLambda0 = new DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0(1);
        defaultScreenshotActionsProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        actionsCallback.providePreviewAction(new PreviewAction(string, defaultScreenshotActionsProvider$$ExternalSyntheticLambda0));
        ActionButtonAppearance actionButtonAppearance = new ActionButtonAppearance(AppCompatResources.getDrawable(context, R.drawable.ic_screenshot_share), (CharSequence) context.getResources().getString(R.string.screenshot_share_label), (CharSequence) context.getResources().getString(R.string.screenshot_share_description), false, 24);
        DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0 defaultScreenshotActionsProvider$$ExternalSyntheticLambda02 = new DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0(2);
        defaultScreenshotActionsProvider$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        actionsCallback.provideActionButton(actionButtonAppearance, true, defaultScreenshotActionsProvider$$ExternalSyntheticLambda02);
        if (screenCaptureRecordFeaturesInteractor.isLargeScreenScreencaptureEnabled()) {
            ActionButtonAppearance actionButtonAppearance2 = new ActionButtonAppearance(AppCompatResources.getDrawable(context, R.drawable.ic_content_copy), (CharSequence) context.getResources().getString(R.string.screenshot_copy_label), (CharSequence) context.getResources().getString(R.string.screenshot_copy_description), false, 24);
            DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0 defaultScreenshotActionsProvider$$ExternalSyntheticLambda03 = new DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0(3);
            defaultScreenshotActionsProvider$$ExternalSyntheticLambda03.f$0 = this;
            VarHandle.storeStoreFence();
            actionsCallback.provideActionButton(actionButtonAppearance2, true, defaultScreenshotActionsProvider$$ExternalSyntheticLambda03);
        } else {
            ActionButtonAppearance actionButtonAppearance3 = new ActionButtonAppearance(AppCompatResources.getDrawable(context, R.drawable.ic_screenshot_edit), (CharSequence) context.getResources().getString(R.string.screenshot_edit_label), (CharSequence) context.getResources().getString(R.string.screenshot_edit_description), false, 24);
            DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0 defaultScreenshotActionsProvider$$ExternalSyntheticLambda04 = new DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0(4);
            defaultScreenshotActionsProvider$$ExternalSyntheticLambda04.f$0 = this;
            VarHandle.storeStoreFence();
            actionsCallback.provideActionButton(actionButtonAppearance3, true, defaultScreenshotActionsProvider$$ExternalSyntheticLambda04);
        }
        if (screenCaptureRecordFeaturesInteractor.isLargeScreenScreencaptureEnabled()) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setType("vnd.android.document/directory");
            intent.addFlags(1);
            intent.addFlags(268435456);
            intent.addFlags(32768);
            if (packageManager.resolveActivity(intent, 0) != null) {
                ActionButtonAppearance actionButtonAppearance4 = new ActionButtonAppearance(context.getDrawable(R.drawable.ic_screen_capture_folder), (CharSequence) context.getResources().getString(R.string.screenshot_open_in_folder_label), (CharSequence) context.getResources().getString(R.string.screenshot_open_in_folder_description), false, 24);
                DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0 defaultScreenshotActionsProvider$$ExternalSyntheticLambda05 = new DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0(5);
                defaultScreenshotActionsProvider$$ExternalSyntheticLambda05.f$0 = this;
                VarHandle.storeStoreFence();
                actionsCallback.provideActionButton(actionButtonAppearance4, true, defaultScreenshotActionsProvider$$ExternalSyntheticLambda05);
            }
        }
    }

    public final ActionExecutor getActionExecutor() {
        return this.actionExecutor;
    }

    public final ScreenshotActionsController.ActionsCallback getActionsCallback() {
        return this.actionsCallback;
    }

    public final ScreenshotData getRequest() {
        return this.request;
    }

    public final UUID getRequestId() {
        return this.requestId;
    }

    @Override // com.android.systemui.screenshot.ScreenshotActionsProvider
    public void onAssistContent(AssistContent assistContent) {
        this.webUri = assistContent != null ? assistContent.getWebUri() : null;
    }

    public final void onDeferrableActionTapped(Function2 function2) {
        ScreenshotSavedResult screenshotSavedResult = this.result;
        if (screenshotSavedResult == null || BuildersKt.launch$default(this.applicationScope, null, null, new DefaultScreenshotActionsProvider$onDeferrableActionTapped$1$1(function2, screenshotSavedResult, null), 3) == null) {
            this.pendingAction = function2;
        }
    }

    public final void onScrollChipInvalidated() {
        this.onScrollClick = null;
    }

    @Override // com.android.systemui.screenshot.ScreenshotActionsProvider
    public void onScrollChipReady(Function1 function1) {
        this.onScrollClick = function1;
        if (this.addedScrollChip) {
            return;
        }
        ScreenshotActionsController.ActionsCallback actionsCallback = this.actionsCallback;
        ActionButtonAppearance actionButtonAppearance = new ActionButtonAppearance(AppCompatResources.getDrawable(this.context, R.drawable.ic_screenshot_scroll), (CharSequence) this.context.getResources().getString(R.string.screenshot_scroll_label), (CharSequence) this.context.getResources().getString(R.string.screenshot_scroll_label), false, 24);
        DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0 defaultScreenshotActionsProvider$$ExternalSyntheticLambda0 = new DefaultScreenshotActionsProvider$$ExternalSyntheticLambda0(0);
        defaultScreenshotActionsProvider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        actionsCallback.provideActionButton(actionButtonAppearance, true, defaultScreenshotActionsProvider$$ExternalSyntheticLambda0);
        this.addedScrollChip = true;
    }

    @Override // com.android.systemui.screenshot.ScreenshotActionsProvider
    public void setCompletedScreenshot(ScreenshotSavedResult screenshotSavedResult) {
        if (this.result != null) {
            Log.e(TAG, "Got a second completed screenshot for existing request!");
            return;
        }
        this.result = screenshotSavedResult;
        Function2 function2 = this.pendingAction;
        if (function2 != null) {
            BuildersKt.launch$default(this.applicationScope, null, null, new DefaultScreenshotActionsProvider$setCompletedScreenshot$1$1(function2, screenshotSavedResult, null), 3);
        }
    }
}
