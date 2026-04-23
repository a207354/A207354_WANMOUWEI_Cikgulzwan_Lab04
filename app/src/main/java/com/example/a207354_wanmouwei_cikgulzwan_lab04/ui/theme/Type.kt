package com.example.a207354_wanmouwei_cikgulzwan_lab04.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val AppTypography = Typography(

    //  标题（大）
    headlineMedium = TextStyle(
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold
    ),

    //  分类标题
    titleLarge = TextStyle(
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold
    ),

    //  卡片标题
    titleMedium = TextStyle(
        fontSize = 16.sp,
        fontWeight = FontWeight.SemiBold
    ),

    //  正文
    bodyMedium = TextStyle(
        fontSize = 13.sp
    ),

    //  副文本（灰色）
    bodySmall = TextStyle(
        fontSize = 12.sp
    )
)