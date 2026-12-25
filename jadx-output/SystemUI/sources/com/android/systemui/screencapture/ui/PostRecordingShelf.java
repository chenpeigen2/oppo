package com.android.systemui.screencapture.ui;

import android.content.Context;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.contextmenu.ContextMenuAreaKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.R;
import com.android.systemui.screencapture.common.ui.compose.LoadIconKt;
import com.android.systemui.screencapture.common.ui.compose.LoadingIconKt;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.android.systemui.screencapture.record.smallscreen.ui.PostRecordSnackbarDialogs;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingActionsViewModel;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingImmediateVideoViewModel;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScopeKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PostRecordingShelf {
    public static final Companion Companion = new Companion();
    public static final long DEFAULT_TIMEOUT;
    private final AccessibilityManager accessibilityManager;
    private final PostRecordingActionsViewModel.Factory actionsViewModelFactory;
    private final Context context;
    private final SystemUIDialog dialog;
    private final SystemUIDialogFactory dialogFactory;
    private final Display display;
    public final int notificationId;
    private final PostRecordSnackbarDialogs postRecordSnackbarDialogs;
    private final Icon thumbnail;
    private final Uri uri;
    private final PostRecordingImmediateVideoViewModel.Factory videoViewModelFactory;
    private final MutableTransitionState visibleState = new MutableTransitionState(Boolean.FALSE);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        PostRecordingShelf create(Uri uri, Icon icon, Display display, int i);
    }

    /* renamed from: $r8$lambda$bZV_g2D_cUW6kEW-iOdESfhFqi8, reason: not valid java name */
    public static Unit m6625$r8$lambda$bZV_g2D_cUW6kEWiOdESfhFqi8(PostRecordingShelf postRecordingShelf) {
        if (postRecordingShelf.dialog.isShowing()) {
            postRecordingShelf.dialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$i07nQhMGpTTETG7wFLHlIjCQueU(PostRecordingShelf postRecordingShelf, SystemUIDialog systemUIDialog, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(451619254, i, -1, "com.android.systemui.screencapture.ui.PostRecordingShelf.dialog.<anonymous> (PostRecordingShelf.kt:113)");
        }
        postRecordingShelf.DialogContent(postRecordingShelf.uri, postRecordingShelf.thumbnail, postRecordingShelf.notificationId, systemUIDialog.getWindow(), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DEFAULT_TIMEOUT = DurationKt.toDuration(6, DurationUnit.SECONDS);
    }

    public PostRecordingShelf(Uri uri, Icon icon, Display display, int i, Context context, SystemUIDialogFactory systemUIDialogFactory, PostRecordingActionsViewModel.Factory factory, PostRecordingImmediateVideoViewModel.Factory factory2, PostRecordSnackbarDialogs postRecordSnackbarDialogs, AccessibilityManager accessibilityManager) {
        this.uri = uri;
        this.thumbnail = icon;
        this.display = display;
        this.notificationId = i;
        this.context = context;
        this.dialogFactory = systemUIDialogFactory;
        this.actionsViewModelFactory = factory;
        this.videoViewModelFactory = factory2;
        this.postRecordSnackbarDialogs = postRecordSnackbarDialogs;
        this.accessibilityManager = accessibilityManager;
        Context contextCreateWindowContext = context.createWindowContext(display, FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT, null);
        PostRecordingShelf$$ExternalSyntheticLambda0 postRecordingShelf$$ExternalSyntheticLambda0 = new PostRecordingShelf$$ExternalSyntheticLambda0();
        postRecordingShelf$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, contextCreateWindowContext, R.style.Theme_SystemUI_Dialog, false, null, null, false, ComposableLambdaKt.composableLambdaInstance(451619254, true, postRecordingShelf$$ExternalSyntheticLambda0), 124);
        Window window = componentSystemUIDialogCreate$default.getWindow();
        window.getClass();
        setupWindow(window);
        PostRecordingShelf$dialog$2$1 postRecordingShelf$dialog$2$1 = new PostRecordingShelf$dialog$2$1();
        postRecordingShelf$dialog$2$1.this$0 = this;
        VarHandle.storeStoreFence();
        componentSystemUIDialogCreate$default.setOnDismissListener(postRecordingShelf$dialog$2$1);
        this.dialog = componentSystemUIDialogCreate$default;
    }

    public static final Object access$scheduleTimeout(PostRecordingShelf postRecordingShelf, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new PostRecordingShelf$scheduleTimeout$2(postRecordingShelf.accessibilityManager.getRecommendedTimeoutMillis((int) Duration.m11083getInWholeMillisecondsimpl(DEFAULT_TIMEOUT), 6), postRecordingShelf, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    private final void setupWindow(Window window) {
        int i = ListPopupWindow$$ExternalSyntheticOutline0.m(this.context) == 1 ? 5 : 3;
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.setTitle("PostRecordingShelf");
        attributes.gravity = i | 80;
        window.setAttributes(attributes);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        window.clearFlags(2);
        window.addFlags(16777216);
        window.addPrivateFlags(536870912);
        window.setType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
        window.setWindowAnimations(-1);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0299  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void DialogContent(android.net.Uri r28, android.graphics.drawable.Icon r29, int r30, android.view.Window r31, androidx.compose.runtime.Composer r32, int r33) {
        /*
            Method dump skipped, instructions count: 973
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.ui.PostRecordingShelf.DialogContent(android.net.Uri, android.graphics.drawable.Icon, int, android.view.Window, androidx.compose.runtime.Composer, int):void");
    }

    public final void PostRecordingThumbnail(DrawableLoaderViewModel drawableLoaderViewModel, ImageBitmap imageBitmap, Modifier modifier, Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1147950972);
        int i2 = i | (composerStartRestartGroup.changed(drawableLoaderViewModel) ? 4 : 2) | (composerStartRestartGroup.changedInstance(imageBitmap) ? 32 : 16) | (composerStartRestartGroup.changed(modifier) ? 256 : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1147950972, i2, -1, "com.android.systemui.screencapture.ui.PostRecordingShelf.PostRecordingThumbnail (PostRecordingShelf.kt:353)");
            }
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            Modifier modifierM464padding3ABfNKs = PaddingKt.m464padding3ABfNKs(BackgroundKt.m138backgroundbw27NRU(modifier, materialTheme.getColorScheme(composerStartRestartGroup, 0).m1190getSurfaceBright0d7_KjU(), RectangleShapeKt.getRectangleShape()), Dp.m4514constructorimpl(4.0f));
            Alignment.Companion companion = Alignment.Companion;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM464padding3ABfNKs);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM2598constructorimpl = Updater.m2598constructorimpl(composerStartRestartGroup);
            ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM2598constructorimpl, currentCompositionLocalMap);
            Updater.m2602setimpl(composerM2598constructorimpl, modifierMaterializeModifier, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl, Integer.valueOf(iHashCode), composerM2598constructorimpl));
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            if (imageBitmap != null) {
                composerStartRestartGroup.startReplaceGroup(1284021447);
                composer2 = composerStartRestartGroup;
                ImageKt.m171Image5hnEew(imageBitmap, StringResources_androidKt.stringResource(R.string.screen_capture_post_recording_shelf_thumbnail_a11y, composerStartRestartGroup, 0), ClipKt.clip(boxScopeInstance.matchParentSize(Modifier.Companion), RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(12.0f))), null, ContentScale.Companion.getCrop(), 0.0f, null, 0, composer2, ((i2 >> 3) & 14) | 24576, 232);
                composer2.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1284419146);
                Modifier.Companion companion3 = Modifier.Companion;
                Modifier modifierM138backgroundbw27NRU = BackgroundKt.m138backgroundbw27NRU(boxScopeInstance.matchParentSize(companion3), materialTheme.getColorScheme(composerStartRestartGroup, 0).m1192getSurfaceContainerHigh0d7_KjU(), RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(Dp.m4514constructorimpl(12.0f)));
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(companion.getCenter(), false);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM138backgroundbw27NRU);
                Function0 constructor2 = companion2.getConstructor();
                if (composerStartRestartGroup.getApplier() == null) {
                    ComposablesKt.invalidApplier();
                    throw null;
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM2598constructorimpl2 = Updater.m2598constructorimpl(composerStartRestartGroup);
                ChangeSize$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, composerM2598constructorimpl2, currentCompositionLocalMap2);
                Updater.m2602setimpl(composerM2598constructorimpl2, modifierMaterializeModifier2, ContextMenuAreaKt$$ExternalSyntheticOutline0.m(companion2, composerM2598constructorimpl2, Integer.valueOf(iHashCode2), composerM2598constructorimpl2));
                LoadingIconKt.m6584LoadingIconFNF3uiM((com.android.systemui.common.shared.model.Icon) LoadIconKt.loadIcon(drawableLoaderViewModel, R.drawable.ic_screen_capture_movie, null, composerStartRestartGroup, (i2 & 14) | 384).getValue(), SizeKt.m504size3ABfNKs(companion3, Dp.m4514constructorimpl(24.0f)), 0L, composerStartRestartGroup, 48, 4);
                composer2 = composerStartRestartGroup;
                composer2.endNode();
                composer2.endReplaceGroup();
            }
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PostRecordingShelf$$ExternalSyntheticLambda13 postRecordingShelf$$ExternalSyntheticLambda13 = new PostRecordingShelf$$ExternalSyntheticLambda13();
            postRecordingShelf$$ExternalSyntheticLambda13.f$0 = this;
            postRecordingShelf$$ExternalSyntheticLambda13.f$1 = drawableLoaderViewModel;
            postRecordingShelf$$ExternalSyntheticLambda13.f$2 = imageBitmap;
            postRecordingShelf$$ExternalSyntheticLambda13.f$3 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(postRecordingShelf$$ExternalSyntheticLambda13);
        }
    }

    public final void hide() {
        if (this.dialog.isShowing()) {
            this.visibleState.setTargetState$animation_core(Boolean.FALSE);
        }
    }

    public final void show() {
        if (this.dialog.isShowing()) {
            return;
        }
        this.visibleState.setTargetState$animation_core(Boolean.TRUE);
        this.dialog.show();
    }
}
