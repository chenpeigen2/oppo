package com.android.systemui.qs.tileimpl;

import com.android.systemui.R;
import com.oplus.systemui.qs.tiles.ScreenRecorderTile;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SubtitleArrayMapping {
    public static final SubtitleArrayMapping INSTANCE = new SubtitleArrayMapping();
    private static final HashMap<String, Integer> subtitleIdsMap;

    static {
        HashMap<String, Integer> map = new HashMap<>();
        subtitleIdsMap = map;
        map.put("internet", Integer.valueOf(R.array.tile_states_internet));
        map.put("wifi", Integer.valueOf(R.array.tile_states_wifi));
        map.put("cell", Integer.valueOf(R.array.tile_states_cell));
        map.put("battery", Integer.valueOf(R.array.tile_states_battery));
        map.put("dnd", Integer.valueOf(R.array.tile_states_dnd));
        map.put("modes_dnd", Integer.valueOf(R.array.tile_states_modes_dnd));
        map.put("flashlight", Integer.valueOf(R.array.tile_states_flashlight));
        map.put("rotation", Integer.valueOf(R.array.tile_states_rotation));
        map.put("bt", Integer.valueOf(R.array.tile_states_bt));
        map.put("airplane", Integer.valueOf(R.array.tile_states_airplane));
        map.put("location", Integer.valueOf(R.array.tile_states_location));
        map.put("hotspot", Integer.valueOf(R.array.tile_states_hotspot));
        map.put("inversion", Integer.valueOf(R.array.tile_states_inversion));
        map.put("saver", Integer.valueOf(R.array.tile_states_saver));
        map.put("dark", Integer.valueOf(R.array.tile_states_dark));
        map.put("work", Integer.valueOf(R.array.tile_states_work));
        map.put("cast", Integer.valueOf(R.array.tile_states_cast));
        map.put("night", Integer.valueOf(R.array.tile_states_night));
        map.put(ScreenRecorderTile.TILE_SPEC, Integer.valueOf(R.array.tile_states_screenrecord));
        map.put("record_issue", Integer.valueOf(R.array.tile_states_record_issue));
        map.put("reverse", Integer.valueOf(R.array.tile_states_reverse));
        map.put("reduce_brightness", Integer.valueOf(R.array.tile_states_reduce_brightness));
        map.put("cameratoggle", Integer.valueOf(R.array.tile_states_cameratoggle));
        map.put("mictoggle", Integer.valueOf(R.array.tile_states_mictoggle));
        map.put("controls", Integer.valueOf(R.array.tile_states_controls));
        map.put("wallet", Integer.valueOf(R.array.tile_states_wallet));
        map.put("qr_code_scanner", Integer.valueOf(R.array.tile_states_qr_code_scanner));
        map.put("alarm", Integer.valueOf(R.array.tile_states_alarm));
        map.put("onehanded", Integer.valueOf(R.array.tile_states_onehanded));
        map.put("color_correction", Integer.valueOf(R.array.tile_states_color_correction));
        map.put("font_scaling", Integer.valueOf(R.array.tile_states_font_scaling));
        map.put("hearing_devices", Integer.valueOf(R.array.tile_states_hearing_devices));
        map.put("notes", Integer.valueOf(R.array.tile_states_notes));
        map.put("desktopeffects", Integer.valueOf(R.array.tile_states_desktopeffects));
    }

    public final int getSubtitleId(String str) {
        Integer num;
        return (str == null || (num = subtitleIdsMap.get(str)) == null) ? R.array.tile_states_default : num.intValue();
    }
}
