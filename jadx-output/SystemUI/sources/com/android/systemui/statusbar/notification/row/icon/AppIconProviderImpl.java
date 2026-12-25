package com.android.systemui.statusbar.notification.row.icon;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.UserHandle;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.FastBitmapDrawable;
import com.android.launcher3.icons.mono.MonoIconThemeController;
import com.android.launcher3.util.UserIconInfo;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.notifications.content.icon.AppIconProvider;
import com.android.systemui.statusbar.notification.collection.NotificationResolverEx;
import com.android.systemui.util.DimensionKt;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.time.SystemClock;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AppIconProviderImpl implements AppIconProvider, Dumpable {
    public static final Companion Companion = new Companion();
    public static final String TAG = "AppIconProviderImpl";
    private final AppIconHelper appIconHelper;
    private final AppIconCache skeletonCache;
    private final AppIconCache standardCache;
    private final Context sysuiContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.icon.AppIconProviderImpl$getOrFetchAppIcon$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $packageName;
        final /* synthetic */ UserHandle $userHandle;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(UserHandle userHandle, String str, Continuation continuation) {
            super(2, continuation);
            this.$packageName = str;
            this.$userHandle = userHandle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$userHandle, this.$packageName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            NotificationResolverEx notificationResolverEx = (NotificationResolverEx) DependencyEx.sDependency.getDependency(NotificationResolverEx.class);
            String str = this.$packageName;
            Integer numBoxInt = Boxing.boxInt(this.$userHandle.getIdentifier());
            this.label = 1;
            Object packageIconWithUserId = notificationResolverEx.getPackageIconWithUserId(str, numBoxInt, this);
            return packageIconWithUserId == coroutine_suspended ? coroutine_suspended : packageIconWithUserId;
        }
    }

    public AppIconProviderImpl(Context context, DumpManager dumpManager, SystemClock systemClock, AppIconHelper appIconHelper) {
        this.sysuiContext = context;
        this.appIconHelper = appIconHelper;
        dumpManager.registerNormalDumpable(TAG, this);
        this.standardCache = new AppIconCache(systemClock);
        this.skeletonCache = new AppIconCache(systemClock);
    }

    private final int getDensityDpi() {
        return this.sysuiContext.getResources().getConfiguration().densityDpi;
    }

    private final int getIconSize() {
        return this.sysuiContext.getResources().getDimensionPixelSize(R.dimen.taskbar_frame_height);
    }

    private final BaseIconFactory getSkeletonIconFactory() {
        return new BaseIconFactory(this.sysuiContext, getDensityDpi(), getIconSize(), false, new MonoIconThemeController(true, new AppIconProviderImpl$$ExternalSyntheticLambda4()), 8);
    }

    private final BaseIconFactory getStandardIconFactory() {
        return new BaseIconFactory(this.sysuiContext, getDensityDpi(), getIconSize(), false, null, 8);
    }

    public final Drawable createIconDrawable(BitmapInfo bitmapInfo, boolean z, boolean z2) {
        FastBitmapDrawable fastBitmapDrawableNewIcon$default = BitmapInfo.newIcon$default(bitmapInfo, this.sysuiContext, z ? 1 : 0, 4);
        fastBitmapDrawableNewIcon$default.setAnimationEnabled(false);
        if (!z2) {
            return fastBitmapDrawableNewIcon$default;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        int iCeil = (int) Math.ceil(DimensionKt.dpToPx(Double.valueOf(0.5d), this.sysuiContext));
        if (iCeil < 1) {
            iCeil = 1;
        }
        gradientDrawable.setStroke(iCeil, Color.argb(81, 255, 255, 255));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawable, fastBitmapDrawableNewIcon$default});
        int iDpToPx = (int) DimensionKt.dpToPx((Number) 1, this.sysuiContext);
        layerDrawable.setLayerInset(0, iDpToPx, iDpToPx, iDpToPx, iDpToPx);
        return layerDrawable;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        printWriterAsIndenting.append("standard cache").println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        printWriterAsIndenting.increaseIndent();
        try {
            this.standardCache.dump(printWriterAsIndenting, strArr);
            printWriterAsIndenting.decreaseIndent();
            printWriterAsIndenting.append("skeleton cache").println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
            printWriterAsIndenting.increaseIndent();
            try {
                this.skeletonCache.dump(printWriterAsIndenting, strArr);
                printWriterAsIndenting.decreaseIndent();
                printWriterAsIndenting.append("icon factory info").println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
                printWriterAsIndenting.increaseIndent();
                try {
                    BaseIconFactory standardIconFactory = getStandardIconFactory();
                    printWriterAsIndenting.println("fullResIconDpi = " + standardIconFactory.fullResIconDpi);
                    printWriterAsIndenting.println("iconSize = " + standardIconFactory.iconBitmapSize);
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public final BitmapInfo fetchAppIconBitmapInfo(BaseIconFactory baseIconFactory, String str, UserHandle userHandle) {
        Drawable unbadgedIcon = this.appIconHelper.getUnbadgedIcon(str, userHandle);
        UserIconInfo userIconInfo = this.appIconHelper.getUserIconInfo(userHandle);
        BaseIconFactory.IconOptions iconOptions = new BaseIconFactory.IconOptions();
        iconOptions.setUser(userIconInfo);
        iconOptions.setBitmapGenerationMode(2);
        iconOptions.setExtractedColor(-16776961);
        return baseIconFactory.createBadgedIconBitmap(unbadgedIcon, iconOptions);
    }

    @Override // com.android.systemui.notifications.content.icon.AppIconProvider
    public Drawable getOrFetchAppIcon(String str, UserHandle userHandle, String str2) {
        Drawable drawable = (Drawable) BuildersKt.runBlocking(EmptyCoroutineContext.INSTANCE, new AnonymousClass1(userHandle, str, null));
        if (drawable != null) {
            return drawable;
        }
        AppIconCache appIconCache = this.standardCache;
        int i = 0;
        AppIconProviderImpl$$ExternalSyntheticLambda0 appIconProviderImpl$$ExternalSyntheticLambda0 = new AppIconProviderImpl$$ExternalSyntheticLambda0(i);
        appIconProviderImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AppIconProviderImpl$$ExternalSyntheticLambda1 appIconProviderImpl$$ExternalSyntheticLambda1 = new AppIconProviderImpl$$ExternalSyntheticLambda1(i);
        appIconProviderImpl$$ExternalSyntheticLambda1.f$0 = this;
        appIconProviderImpl$$ExternalSyntheticLambda1.f$1 = str;
        appIconProviderImpl$$ExternalSyntheticLambda1.f$2 = userHandle;
        VarHandle.storeStoreFence();
        return appIconCache.getOrFetchAppIcon(str, userHandle, str2, appIconProviderImpl$$ExternalSyntheticLambda0, appIconProviderImpl$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.notifications.content.icon.AppIconProvider
    public Drawable getOrFetchSkeletonAppIcon(String str, UserHandle userHandle) {
        AppIconCache appIconCache = this.skeletonCache;
        int i = 1;
        AppIconProviderImpl$$ExternalSyntheticLambda0 appIconProviderImpl$$ExternalSyntheticLambda0 = new AppIconProviderImpl$$ExternalSyntheticLambda0(i);
        appIconProviderImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AppIconProviderImpl$$ExternalSyntheticLambda1 appIconProviderImpl$$ExternalSyntheticLambda1 = new AppIconProviderImpl$$ExternalSyntheticLambda1(i);
        appIconProviderImpl$$ExternalSyntheticLambda1.f$0 = this;
        appIconProviderImpl$$ExternalSyntheticLambda1.f$1 = str;
        appIconProviderImpl$$ExternalSyntheticLambda1.f$2 = userHandle;
        VarHandle.storeStoreFence();
        return appIconCache.getOrFetchAppIcon(str, null, "SKELETON", appIconProviderImpl$$ExternalSyntheticLambda0, appIconProviderImpl$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.notifications.content.icon.AppIconProvider
    public void purgeCache(Collection<String> collection) {
        this.standardCache.purgeCache(collection);
        this.skeletonCache.purgeCache(collection);
    }
}
