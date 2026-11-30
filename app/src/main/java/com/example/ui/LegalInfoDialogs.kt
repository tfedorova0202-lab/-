package com.example.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Policy
import androidx.compose.material.icons.filled.Security
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun FinancialDisclaimerDialog(
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    AlertDialog(
        properties = SecureUiHelper.dialogProperties(context),
        onDismissRequest = onDismiss,
        icon = { Icon(Icons.Default.Security, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
        title = { Text("Юридический дисклеймер", style = MaterialTheme.typography.titleMedium) },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "1. ПРАВОВОЙ СТАТУС СЕРВИСА:\n" +
                        "Мобильное приложение «ЮрПомощник» является персональным правовым калькулятором, справочно-аналитическим сервисом и реестром личного учета задолженностей. Приложение НЕ является государственным органом и НЕ аффилировано с ФССП России, Банком России (ЦБ РФ) или судами РФ.\n\n" +
                        "2. НЕ ЯВЛЯЕТСЯ КРЕДИТОРОМ:\n" +
                        "Сервис НЕ ЯВЛЯЕТСЯ банком, МФО (МФК/МКК) или кредитным брокером, НЕ ВЫДАЕТ займы и кредиты и НЕ оказывает посреднических услуг по получению займов.\n\n" +
                        "3. СПРАВОЧНО-РАСЧЕТНЫЙ ХАРАКТЕР:\n" +
                        "Все расчеты «План / Факт» и срез неустоек основаны на открытых нормах законодательства РФ (ст. 333, 809 ГК РФ, ч. 23 ст. 5 ФЗ № 353-ФЗ). Итоговые суммы снижения подлежат утверждению судом или соглашением сторон и не заменяют очную консультацию адвоката.\n\n" +
                        "4. СВЕРКА ДОКУМЕНТОВ И ОТВЕТОВ ИИ:\n" +
                        "Сформированные процессуальные шаблоны и ответы ИИ носят справочный характер и требуют обязательной проверки пользователем перед подачей в суд, ФССП или кредитору.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                modifier = Modifier.testTag("disclaimer_confirm_button")
            ) {
                Text("Понятно")
            }
        }
    )
}

@Composable
fun PrivacyPolicyDialog(
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    AlertDialog(
        properties = SecureUiHelper.dialogProperties(context),
        onDismissRequest = onDismiss,
        icon = { Icon(Icons.Default.Policy, contentDescription = null, tint = MaterialTheme.colorScheme.primary) },
        title = { Text("Политика конфиденциальности (152-ФЗ)", style = MaterialTheme.typography.titleMedium) },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "1. ЛОКАЛЬНОЕ ХРАНЕНИЕ И ПЕСОЧНИЦА ANDROID:\n" +
                        "По умолчанию реестр долгов хранится в локальной базе SQLite/Room (debts_database) внутри изолированной песочницы приложения (Android App Sandbox; база не использует дополнительное шифрование SQLCipher). PIN-код хранится только в виде солёного криптографического хэша PBKDF2-SHA256. Системное резервное копирование Android Auto Backup и перенос D2D отключены (allowBackup=false).\n\n" +
                        "2. ОБЛАЧНАЯ СИНХРОНИЗАЦИЯ (ОПЦИОНАЛЬНО):\n" +
                        "Только при добровольном входе через Google-аккаунт (Firebase Auth) записи реестра долгов и базовые метаданные профиля (UID, email, displayName) синхронизируются с Google Cloud Firestore. Это влечёт трансграничную передачу данных на серверы Google (ст. 12 ФЗ № 152-ФЗ). В режиме «Инкогнито» облачные сервисы не инициализируются и синхронизация не выполняется.\n\n" +
                        "3. НЕЙРОСЕТЕВОЙ АНАЛИЗ (GOOGLE GEMINI API):\n" +
                        "При отправке текстовых сообщений в ИИ встроенный фильтр PiiRedactor автоматически маскирует номера паспортов, карт, СНИЛС, ИНН, телефоны и email до отправки по HTTPS/TLS. При загрузке PDF/фотографий БКИ и договоров файлы передаются целиком без графического замазывания — перед отправкой запрашивается отдельное явное согласие пользователя.\n\n" +
                        "4. ОТСУТСТВИЕ РЕКЛАМЫ И ПЕРЕДАЧИ ТРЕТЬИМ ЛИЦАМ:\n" +
                        "Приложение не содержит рекламных SDK и трекеров, не продаёт и не передаёт данные кредиторам, БКИ или коллекторским агентствам.\n\n" +
                        "5. ПОЛНОЕ УДАЛЕНИЕ ДАННЫХ И АККАУНТА:\n" +
                        "В разделе «Профиль» -> «Удалить все персональные данные и реестр» выполняется безвозвратное удаление локальной БД Room (с очисткой SQLite VACUUM), настроек, кэша PDF/CSV, журнала жалоб на ИИ, а при активной Google-сессии — документов Firestore и учётной записи Firebase Auth.",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                modifier = Modifier.testTag("privacy_policy_confirm_button")
            ) {
                Text("Понятно")
            }
        }
    )
}
