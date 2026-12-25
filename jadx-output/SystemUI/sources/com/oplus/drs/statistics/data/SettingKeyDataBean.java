package com.oplus.drs.statistics.data;

import android.content.Context;
import com.oplus.drs.statistics.agent.StaticPeriodDataRecord;
import com.oplus.drs.statistics.util.VersionUtil;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class SettingKeyDataBean extends CommonBean {
    private final int mEventType;

    public SettingKeyDataBean(Context context, String str, String str2, String str3) {
        super(context, str, str2);
        int i = VersionUtil.isSupportPeriodData(context) ? 1020 : 1006;
        this.mEventType = i;
        addTrackInfo("dataType", i);
        setLogMap(str3);
    }

    @Override // com.oplus.drs.statistics.data.CommonBean, com.oplus.drs.statistics.data.TrackEvent
    public int getEventType() {
        return this.mEventType;
    }

    public void setLogMap(List<SettingKeyBean> list) {
        super.setLogMap(StaticPeriodDataRecord.list2JsonObject(list).toString());
    }

    @Override // com.oplus.drs.statistics.data.CommonBean
    public String toString() {
        return " type is :" + getEventType() + ", tag is :" + getLogTag() + ", eventID is :" + getEventID() + ", map is :" + getLogMap();
    }

    public SettingKeyDataBean(Context context) {
        super(context);
        int i = VersionUtil.isSupportPeriodData(context) ? 1020 : 1006;
        this.mEventType = i;
        addTrackInfo("dataType", i);
    }
}
