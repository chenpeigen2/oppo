package com.oplusos.systemui.common.olivelink;

import com.innopeaktech.olivelink.server_1_18.OliveLink;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OliveLinkBezierAdapter implements CubicBezier {
    private final OliveLink.CubicBezier bezier;

    public OliveLinkBezierAdapter(OliveLink.CubicBezier cubicBezier) {
        this.bezier = cubicBezier;
    }

    @Override // com.oplusos.systemui.common.olivelink.CubicBezier
    public final float x1() {
        return this.bezier.x1();
    }

    @Override // com.oplusos.systemui.common.olivelink.CubicBezier
    public final float x2() {
        return this.bezier.x2();
    }

    @Override // com.oplusos.systemui.common.olivelink.CubicBezier
    public final float y1() {
        return this.bezier.y1();
    }

    @Override // com.oplusos.systemui.common.olivelink.CubicBezier
    public final float y2() {
        return this.bezier.y2();
    }
}
