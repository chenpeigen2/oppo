package com.oplus.systemui.notification.envelope;

import dagger.Lazy;
import dagger.MembersInjector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class EnvelopeHandler_MembersInjector implements MembersInjector {
    public static void injectMEnvelopeHelper(WeChatEnvelopeHandler weChatEnvelopeHandler, Lazy lazy) {
        weChatEnvelopeHandler.mEnvelopeHelper = lazy;
    }

    public static void injectMHeadsUpHelper(WeChatEnvelopeHandler weChatEnvelopeHandler, Lazy lazy) {
        weChatEnvelopeHandler.mHeadsUpHelper = lazy;
    }

    public static void injectMPrivacyHelper(WeChatEnvelopeHandler weChatEnvelopeHandler, Lazy lazy) {
        weChatEnvelopeHandler.mPrivacyHelper = lazy;
    }
}
