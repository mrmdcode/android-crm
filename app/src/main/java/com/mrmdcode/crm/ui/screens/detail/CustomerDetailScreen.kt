package com.mrmdcode.crm.ui.screens.detail

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Sms
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mrmdcode.crm.CrmApplication
import com.mrmdcode.crm.R
import com.mrmdcode.crm.ui.components.ConfirmDeleteDialog
import com.mrmdcode.crm.ui.components.CustomerAvatar
import com.mrmdcode.crm.ui.components.StatusChip
import com.mrmdcode.crm.viewmodel.CustomerDetailViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomerDetailScreen(
    application: CrmApplication,
    customerId: Long,
    onEditClick: () -> Unit,
    onDeleted: () -> Unit,
    onBack: () -> Unit
) {
    val viewModel: CustomerDetailViewModel = viewModel(
        factory = CustomerDetailViewModel.Factory(application.repository, customerId)
    )
    val customer by viewModel.customer.collectAsState()
    val context = LocalContext.current
    var showDeleteDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.customer_details)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.back))
                    }
                },
                actions = {
                    IconButton(onClick = onEditClick) {
                        Icon(Icons.Default.Edit, contentDescription = stringResource(R.string.edit))
                    }
                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(Icons.Default.Delete, contentDescription = stringResource(R.string.delete))
                    }
                }
            )
        }
    ) { padding ->
        val current = customer
        if (current == null) {
            Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CustomerAvatar(name = current.fullName)
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(current.fullName, style = MaterialTheme.typography.headlineSmall)
                        Spacer(modifier = Modifier.height(4.dp))
                        StatusChip(status = current.status)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                    QuickActionButton(
                        icon = Icons.Default.Call,
                        label = stringResource(R.string.call),
                        onClick = {
                            context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:${current.phone}")))
                        }
                    )
                    QuickActionButton(
                        icon = Icons.Default.Sms,
                        label = stringResource(R.string.sms),
                        onClick = {
                            context.startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:${current.phone}")))
                        }
                    )
                    if (current.email.isNotBlank()) {
                        QuickActionButton(
                            icon = Icons.Default.Email,
                            label = stringResource(R.string.email),
                            onClick = {
                                context.startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:${current.email}")))
                            }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                DetailField(label = stringResource(R.string.phone), value = current.phone)
                if (current.email.isNotBlank()) {
                    DetailField(label = stringResource(R.string.email), value = current.email)
                }
                if (current.company.isNotBlank()) {
                    DetailField(label = stringResource(R.string.company), value = current.company)
                }
                if (current.address.isNotBlank()) {
                    DetailField(label = stringResource(R.string.address), value = current.address)
                }
                if (current.notes.isNotBlank()) {
                    DetailField(label = stringResource(R.string.notes), value = current.notes)
                }
            }
        }
    }

    if (showDeleteDialog) {
        val current = customer
        if (current != null) {
            ConfirmDeleteDialog(
                customerName = current.fullName,
                onConfirm = {
                    viewModel.deleteCustomer(current) { onDeleted() }
                    showDeleteDialog = false
                },
                onDismiss = { showDeleteDialog = false }
            )
        }
    }
}

@Composable
private fun QuickActionButton(icon: ImageVector, label: String, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        FilledTonalIconButton(onClick = onClick) {
            Icon(icon, contentDescription = label)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(label, style = MaterialTheme.typography.labelSmall)
    }
}

@Composable
private fun DetailField(label: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.bodyLarge)
    }
}
