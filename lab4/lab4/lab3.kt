package com.example.lab3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.NumberFormat
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TipTimeLayout()
                }
            }
        }
    }
}

/**
 * Giao diện chính tính toán tiền tip (Tip Time)
 */
@Composable
fun TipTimeLayout() {
    // Trạng thái lưu số tiền hóa đơn và % tip người dùng nhập
    var amountInput by remember { mutableStateOf("") }
    var tipInput by remember { mutableStateOf("") }
    var roundUp by remember { mutableStateOf(false) }

    // Chuyển đổi chuỗi nhập sang số Double
    val amount = amountInput.toDoubleOrNull() ?: 0.0
    val tipPercent = tipInput.toDoubleOrNull() ?: 0.0
    val tip = calculateTip(amount, tipPercent, roundUp)

    Column(
        modifier = Modifier
            .statusBarsPadding()
            .padding(horizontal = 40.dp)
            .verticalScroll(rememberScrollState())
            .safeDrawingPadding()
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Tiêu đề "Calculate Tip" ở góc trên bên trái
        Text(
            text = "Calculate Tip",
            modifier = Modifier
                .padding(bottom = 16.dp, top = 40.dp)
                .align(alignment = Alignment.Start),
            fontSize = 16.sp,
            color = Color(0xFF49454F),
            fontWeight = FontWeight.Medium
        )

        // Ô nhập số tiền hóa đơn (Bill Amount) có icon tờ tiền
        EditNumberField(
            label = "Bill Amount",
            leadingIcon = { BillLeadingIcon() },
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Next
            ),
            value = amountInput,
            onValueChanged = { amountInput = it },
            modifier = Modifier
                .padding(bottom = 16.dp)
                .fillMaxWidth()
        )

        // Ô nhập % tiền tip (Tip Percentage) có icon %
        EditNumberField(
            label = "Tip Percentage",
            leadingIcon = { PercentLeadingIcon() },
            keyboardOptions = KeyboardOptions.Default.copy(
                keyboardType = KeyboardType.Number,
                imeAction = ImeAction.Done
            ),
            value = tipInput,
            onValueChanged = { tipInput = it },
            modifier = Modifier
                .padding(bottom = 16.dp)
                .fillMaxWidth()
        )

        // Hàng chuyển đổi làm tròn tiền tip (Round up tip?) với Switch toggle
        RoundTheTipRow(
            roundUp = roundUp,
            onRoundUpChanged = { roundUp = it },
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // Hiển thị kết quả tiền tip (Căn giữa màn hình, chữ đậm to)
        Text(
            text = "Tip Amount: $tip",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1D1B20),
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(150.dp))
    }
}

/**
 * Component ô nhập dữ liệu số (TextField có màu nền hồng nhạt như hình mẫu)
 */
@Composable
fun EditNumberField(
    label: String,
    leadingIcon: @Composable (() -> Unit)? = null,
    keyboardOptions: KeyboardOptions,
    value: String,
    onValueChanged: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    TextField(
        value = value,
        singleLine = true,
        leadingIcon = leadingIcon,
        modifier = modifier,
        onValueChange = onValueChanged,
        label = { Text(text = label) },
        keyboardOptions = keyboardOptions,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color(0xFFF4D8DF),
            unfocusedContainerColor = Color(0xFFF4D8DF),
            focusedIndicatorColor = Color(0xFF49454F),
            unfocusedIndicatorColor = Color(0xFF79747E),
            focusedLabelColor = Color(0xFF49454F),
            unfocusedLabelColor = Color(0xFF49454F),
            cursorColor = Color(0xFF49454F)
        )
    )
}

/**
 * Hàng chứa Text "Round up tip?" và nút gạt Switch
 */
@Composable
fun RoundTheTipRow(
    roundUp: Boolean,
    onRoundUpChanged: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .size(48.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Round up tip?",
            fontSize = 15.sp,
            color = Color(0xFF1D1B20)
        )
        Spacer(modifier = Modifier.weight(1f))
        Switch(
            checked = roundUp,
            onCheckedChange = onRoundUpChanged,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color(0xFF6750A4),
                checkedTrackColor = Color(0xFFE8DEF8),
                uncheckedThumbColor = Color(0xFF79747E),
                uncheckedTrackColor = Color(0xFFE8D1D7),
                uncheckedBorderColor = Color(0xFF79747E)
            )
        )
    }
}

/**
 * Icon tờ tiền mặt (Bill Icon) vẽ trực tiếp bằng Canvas
 * Đảm bảo hiển thị đúng như thiết kế và không bị lỗi thiếu file trong res/drawable
 */
@Composable
fun BillLeadingIcon(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.size(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val stroke = Stroke(
                width = 1.8.dp.toPx(),
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
            // Khung ngoài tờ tiền
            drawRoundRect(
                color = Color(0xFF49454F),
                topLeft = Offset(2.dp.toPx(), 5.dp.toPx()),
                size = Size(20.dp.toPx(), 14.dp.toPx()),
                cornerRadius = CornerRadius(2.dp.toPx()),
                style = stroke
            )
            // Vòng tròn ở giữa
            drawCircle(
                color = Color(0xFF49454F),
                radius = 2.5.dp.toPx(),
                center = center,
                style = stroke
            )
            // Vạch mép trái
            drawLine(
                color = Color(0xFF49454F),
                start = Offset(5.5.dp.toPx(), 8.5.dp.toPx()),
                end = Offset(5.5.dp.toPx(), 15.5.dp.toPx()),
                strokeWidth = 1.6.dp.toPx(),
                cap = StrokeCap.Round
            )
            // Vạch mép phải
            drawLine(
                color = Color(0xFF49454F),
                start = Offset(18.5.dp.toPx(), 8.5.dp.toPx()),
                end = Offset(18.5.dp.toPx(), 15.5.dp.toPx()),
                strokeWidth = 1.6.dp.toPx(),
                cap = StrokeCap.Round
            )
        }
    }
}

/**
 * Icon phần trăm (%) hiển thị ở ô Tip Percentage
 */
@Composable
fun PercentLeadingIcon(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.size(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "%",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF49454F)
        )
    }
}

/**
 * Hàm tính toán tiền tip theo số tiền, % tip và tùy chọn làm tròn
 */
private fun calculateTip(amount: Double, tipPercent: Double = 15.0, roundUp: Boolean): String {
    var tip = tipPercent / 100 * amount
    if (roundUp) {
        tip = kotlin.math.ceil(tip)
    }
    // Định dạng theo chuẩn tiền tệ USD ($0.00) đúng như ảnh mẫu
    return NumberFormat.getCurrencyInstance(Locale.US).format(tip)
}

/**
 * Xem trước giao diện trong Android Studio
 */
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TipTimeLayoutPreview() {
    MaterialTheme {
        TipTimeLayout()
    }
}
