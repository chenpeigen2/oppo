package com.oplus.vfxsdk.common.api;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IPlayer {
    void pause();

    void play();

    void seekTo(double d);

    void setLoop(boolean z);

    void setSpeed(float f);

    void stop();
}
