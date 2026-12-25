package com.oplus.vfxsdk.rsview;

import com.oplus.vfxsdk.common.ChannelData;
import com.oplus.vfxsdk.common.UniformType;
import com.oplus.vfxsdk.common.parameter.IUpdate;
import java.util.ArrayList;
import kotlin.jvm.internal.SpreadBuilder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RuntimeShaderAnimator$doInit$1$1$1 implements IUpdate {
    public /* synthetic */ ChannelData $uniformData;
    public /* synthetic */ RuntimeShaderAnimator this$0;

    @Override // com.oplus.vfxsdk.common.parameter.IUpdate
    public void updateValue(String str, Object obj) {
        RuntimeShaderAnimator runtimeShaderAnimator = this.this$0;
        ChannelData channelData = this.$uniformData;
        if (channelData.getType() != UniformType.Vec2 && channelData.getType() != UniformType.Vec3 && channelData.getType() != UniformType.Vec4 && channelData.getType() != UniformType.Color) {
            runtimeShaderAnimator.setParameter(str, Boolean.TRUE, obj);
            return;
        }
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(Boolean.TRUE);
        float[] fArr = (float[]) obj;
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f : fArr) {
            arrayList.add(Float.valueOf(f));
        }
        spreadBuilder.addSpread(arrayList.toArray(new Object[0]));
        runtimeShaderAnimator.setParameter(str, spreadBuilder.list.toArray(new Object[spreadBuilder.list.size()]));
    }

    @Override // com.oplus.vfxsdk.common.parameter.IUpdate
    public void updateValueIndex(ChannelData channelData, String str, Object obj, int i) {
        IUpdate.DefaultImpls.updateValueIndex(this, channelData, str, obj, i);
    }
}
