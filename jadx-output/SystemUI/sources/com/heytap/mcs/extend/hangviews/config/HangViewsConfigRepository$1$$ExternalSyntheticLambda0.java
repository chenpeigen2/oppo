package com.heytap.mcs.extend.hangviews.config;

import android.net.Uri;
import com.heytap.mcs.extend.hangviews.config.HangViewsConfigRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HangViewsConfigRepository$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ HangViewsConfigRepository.AnonymousClass1 f$0;
    public /* synthetic */ Uri f$1;

    @Override // java.lang.Runnable
    public final void run() {
        HangViewsConfigRepository.AnonymousClass1 anonymousClass1 = this.f$0;
        Uri uri = this.f$1;
        HangViewsConfigRepository hangViewsConfigRepository = HangViewsConfigRepository.this;
        Uri uri2 = HangViewsConfigRepository.URI_BUTTON_CONFIGURE;
        if (uri == null) {
            return;
        }
        if (HangViewsConfigRepository.URI_BUTTON_CONFIGURE.equals(uri)) {
            hangViewsConfigRepository.reloadButtonConfigure();
        } else if (HangViewsConfigRepository.URI_CHANNEL_WHITELIST.equals(uri)) {
            hangViewsConfigRepository.reloadWhitelist();
        }
    }
}
