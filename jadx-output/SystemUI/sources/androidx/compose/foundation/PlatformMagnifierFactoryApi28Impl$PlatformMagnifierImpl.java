package androidx.compose.foundation;

import android.widget.Magnifier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl implements PlatformMagnifier {
    private final Magnifier magnifier;

    public PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl(Magnifier magnifier) {
        this.magnifier = magnifier;
    }

    public final void dismiss() {
        this.magnifier.dismiss();
    }

    public final Magnifier getMagnifier() {
        return this.magnifier;
    }

    @Override // androidx.compose.foundation.PlatformMagnifier
    /* renamed from: getSize-YbymL2g */
    public long mo194getSizeYbymL2g() {
        return (this.magnifier.getWidth() << 32) | (this.magnifier.getHeight() & 4294967295L);
    }

    @Override // androidx.compose.foundation.PlatformMagnifier
    /* renamed from: update-Wko1d7g */
    public void mo195updateWko1d7g(long j, long j2, float f) {
        this.magnifier.show(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
    }

    public final void updateContent() {
        this.magnifier.update();
    }
}
