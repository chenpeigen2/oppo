package com.android.systemui.screenshot.policy;

import android.content.ComponentName;
import android.content.Context;
import android.os.Process;
import com.android.systemui.SystemUIService;
import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordFeaturesInteractor;
import com.android.systemui.screenshot.ImageCapture;
import com.android.systemui.screenshot.ScreenshotRequestProcessor;
import com.android.systemui.screenshot.data.repository.DisplayContentRepository;
import java.util.List;
import javax.inject.Provider;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ScreenshotPolicyModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final List<CapturePolicy> bindCapturePolicyList(PrivateProfilePolicy privateProfilePolicy, WorkProfilePolicy workProfilePolicy) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new CapturePolicy[]{workProfilePolicy, privateProfilePolicy});
        }

        public final ScreenshotRequestProcessor bindScreenshotRequestProcessor(Context context, CoroutineDispatcher coroutineDispatcher, ImageCapture imageCapture, DisplayContentRepository displayContentRepository, Provider provider, ScreenshotPolicy screenshotPolicy, ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor) {
            return new PolicyRequestProcessor(coroutineDispatcher, imageCapture, displayContentRepository, (List) provider.get(), screenshotPolicy, Process.myUserHandle(), new ComponentName(context.getPackageName(), SystemUIService.class.toString()), screenCaptureRecordFeaturesInteractor);
        }
    }

    static List<CapturePolicy> bindCapturePolicyList(PrivateProfilePolicy privateProfilePolicy, WorkProfilePolicy workProfilePolicy) {
        return Companion.bindCapturePolicyList(privateProfilePolicy, workProfilePolicy);
    }

    static ScreenshotRequestProcessor bindScreenshotRequestProcessor(Context context, CoroutineDispatcher coroutineDispatcher, ImageCapture imageCapture, DisplayContentRepository displayContentRepository, Provider provider, ScreenshotPolicy screenshotPolicy, ScreenCaptureRecordFeaturesInteractor screenCaptureRecordFeaturesInteractor) {
        return Companion.bindScreenshotRequestProcessor(context, coroutineDispatcher, imageCapture, displayContentRepository, provider, screenshotPolicy, screenCaptureRecordFeaturesInteractor);
    }
}
